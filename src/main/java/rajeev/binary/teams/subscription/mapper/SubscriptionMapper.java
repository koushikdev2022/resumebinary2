package rajeev.binary.teams.subscription.mapper;

import rajeev.binary.teams.subscription.dto.SubscriptionDto;
import rajeev.binary.teams.subscription.dto.projection.SubscriptionProjectionDto;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SubscriptionMapper {

    private SubscriptionMapper() {}

    public static SubscriptionDto toDto(SubscriptionEntity entity) {
        if (entity == null) return null;

        return SubscriptionDto.builder()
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
                .build();
    }

    public static SubscriptionDto fromProjection(SubscriptionProjectionDto projection) {
        if (projection == null) return null;

        return SubscriptionDto.builder()
                .id(projection.getId())
                .organizationId(projection.getOrganizationId())
                .planId(projection.getPlanId())
                .razorpaySubscriptionId(projection.getRazorpaySubscriptionId())
                .razorpayPaymentId(projection.getRazorpayPaymentId())
                .razorpayOrderId(projection.getRazorpayOrderId())
                .status(projection.getStatus())
                .startDate(projection.getStartDate())
                .endDate(projection.getEndDate())
                .trialEndDate(projection.getTrialEndDate())
                .cancelledAt(projection.getCancelledAt())
                .amount(projection.getAmount())
                .currency(projection.getCurrency())
                .isActive(projection.getIsActive())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .build();
    }

    public static List<SubscriptionDto> toDtoList(List<SubscriptionEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream().map(SubscriptionMapper::toDto).collect(Collectors.toList());
    }

    public static List<SubscriptionDto> projectionToDtoList(List<SubscriptionProjectionDto> projections) {
        if (projections == null || projections.isEmpty()) return Collections.emptyList();
        return projections.stream().map(SubscriptionMapper::fromProjection).collect(Collectors.toList());
    }
}
