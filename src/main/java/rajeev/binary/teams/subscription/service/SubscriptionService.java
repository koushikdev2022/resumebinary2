package rajeev.binary.teams.subscription.service;

import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.plan.entity.PlanEntity;
import rajeev.binary.teams.plan.repository.PlanRepository;
import rajeev.binary.teams.subscription.dto.SubscriptionDto;
import rajeev.binary.teams.subscription.dto.projection.SubscriptionProjectionDto;
import rajeev.binary.teams.subscription.dto.request.CreateSubscriptionRequest;
import rajeev.binary.teams.subscription.dto.request.VerifyPaymentRequest;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;
import rajeev.binary.teams.subscription.mapper.SubscriptionMapper;
import rajeev.binary.teams.subscription.repository.SubscriptionRepository;
import rajeev.binary.teams.subscription.repository.specification.SubscriptionSpecifications;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;

    @Value("${razorpay.key.id}")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;

    public SubscriptionDto createSubscription(CreateSubscriptionRequest request, Long organizationId) {
        PlanEntity plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found: " + request.getPlanId()));

        if (plan.getRazorpayPlanId() == null || plan.getRazorpayPlanId().isBlank()) {
            throw new RuntimeException("Razorpay plan not configured for: " + plan.getName());
        }

        subscriptionRepository.findByOrganizationIdAndStatus(organizationId, "active")
                .ifPresent(existing -> {
                    throw new IllegalStateException("Organization already has an active subscription");
                });

        try {
            RazorpayClient client = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

            JSONObject subscriptionRequest = new JSONObject();
            subscriptionRequest.put("plan_id", plan.getRazorpayPlanId());
            subscriptionRequest.put("total_count", 12);
            subscriptionRequest.put("quantity", 1);

            com.razorpay.Subscription razorpaySubscription = client.subscriptions.create(subscriptionRequest);

            SubscriptionEntity entity = SubscriptionEntity.builder()
                    .organizationId(organizationId)
                    .planId(plan.getId())
                    .razorpaySubscriptionId(razorpaySubscription.get("id"))
                    .amount(plan.getPrice().multiply(BigDecimal.valueOf(100)).setScale(0, java.math.RoundingMode.UP))
                    .currency("INR")
                    .status("created")
                    .build();

            return SubscriptionMapper.toDto(subscriptionRepository.save(entity));

        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create Razorpay subscription: " + e.getMessage());
        }
    }

    public SubscriptionDto verifyPayment(VerifyPaymentRequest request) {
        SubscriptionEntity entity = subscriptionRepository
                .findByRazorpaySubscriptionId(request.getRazorpaySubscriptionId())
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + request.getRazorpaySubscriptionId()));

        if (!verifySignature(request.getRazorpayPaymentId(), request.getRazorpaySubscriptionId(), request.getRazorpaySignature())) {
            throw new IllegalStateException("Invalid payment signature");
        }

        entity.setRazorpayPaymentId(request.getRazorpayPaymentId());
        entity.setRazorpaySignature(request.getRazorpaySignature());
        entity.setStatus("active");
        entity.setStartDate(LocalDateTime.now());
        entity.setEndDate(LocalDateTime.now().plusMonths(1));

        return SubscriptionMapper.toDto(subscriptionRepository.save(entity));
    }

    public List<SubscriptionDto> getCurrentSubscription(Long organizationId) {
        Specification<SubscriptionEntity> spec = SubscriptionSpecifications.hasOrganizationId(organizationId)
                .and(SubscriptionSpecifications.isActive());
        List<SubscriptionProjectionDto> projections = subscriptionRepository.findBy(spec,
                query -> query.as(SubscriptionProjectionDto.class).all()
        );
        return SubscriptionMapper.projectionToDtoList(projections);
    }

    public List<SubscriptionDto> getAllSubscriptions(Long organizationId) {
        Specification<SubscriptionEntity> spec = SubscriptionSpecifications.hasOrganizationId(organizationId);
        List<SubscriptionProjectionDto> projections = subscriptionRepository.findBy(spec,
                query -> query.as(SubscriptionProjectionDto.class).all()
        );
        return SubscriptionMapper.projectionToDtoList(projections);
    }

    public SubscriptionDto cancelSubscription(Long id, Long organizationId) {
        SubscriptionEntity entity = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found: " + id));

        if (!entity.getOrganizationId().equals(organizationId)) {
            throw new IllegalStateException("Access denied to this subscription");
        }

        if (!"active".equals(entity.getStatus())) {
            throw new IllegalStateException("Only active subscriptions can be cancelled");
        }

        try {
            RazorpayClient client = new RazorpayClient(razorpayKeyId, razorpayKeySecret);
            JSONObject cancelRequest = new JSONObject();
            cancelRequest.put("cancel_at_cycle_end", 1);
            client.subscriptions.cancel(entity.getRazorpaySubscriptionId(), cancelRequest);

            entity.setStatus("cancelled");
            entity.setCancelledAt(LocalDateTime.now());
            entity.setIsActive(false);

            return SubscriptionMapper.toDto(subscriptionRepository.save(entity));

        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to cancel Razorpay subscription: " + e.getMessage());
        }
    }

    private boolean verifySignature(String paymentId, String subscriptionId, String signature) {
        try {
            String payload = paymentId + "|" + subscriptionId;
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(razorpayKeySecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hash = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            String generated = HexFormat.of().formatHex(hash);
            return generated.equals(signature);
        } catch (Exception e) {
            throw new RuntimeException("Signature verification failed: " + e.getMessage());
        }
    }
}
