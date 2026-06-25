package rajeev.binary.teams.admin.subscription.mapper;

import rajeev.binary.teams.admin.plan.mapper.PlanAdminMapper;
import rajeev.binary.teams.admin.subscription.dto.SubscriptionAdminDto;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

import java.util.List;
import java.util.stream.Collectors;

public class SubscriptionAdminMapper {

    /**
     * Converts SubscriptionEntity to SubscriptionAdminDto including the nested plan details
     */
    public static SubscriptionAdminDto toDto(SubscriptionEntity entity) {
        if (entity == null) {
            return null;
        }

        return SubscriptionAdminDto.builder()
                .id(entity.getId())
                .organizationId(entity.getOrganizationId())
                .planId(entity.getPlanId())
                .razorpaySubscriptionId(entity.getRazorpaySubscriptionId())
                .razorpayPaymentId(entity.getRazorpayPaymentId())
                .razorpayOrderId(entity.getRazorpayOrderId())
                .razorpaySignature(entity.getRazorpaySignature())
                .status(entity.getStatus())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .trialEndDate(entity.getTrialEndDate())
                .cancelledAt(entity.getCancelledAt())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                // Reuses your existing PlanAdminMapper to map the nested fetch data cleanly
                .planAdminDto(PlanAdminMapper.toDto(entity.getPlan()))
                .build();
    }

    /**
     * Helper to batch transform a list of entities to DTOs
     */
    public static List<SubscriptionAdminDto> toDtoList(List<SubscriptionEntity> entities) {
        if (entities == null) {
            return List.of();
        }
        return entities.stream()
                .map(SubscriptionAdminMapper::toDto)
                .collect(Collectors.toList());
    }
}
