package rajeev.binary.teams.admin.subscription.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionAdminDto {
    private Long id;
    private Long organizationId;
    private Long planId;
    private String razorpaySubscriptionId;
    private String razorpayPaymentId;
    private String razorpayOrderId;
    private String razorpaySignature;
    private String status;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private LocalDateTime trialEndDate;
    private LocalDateTime cancelledAt;
    private BigDecimal amount;
    private String currency;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PlanAdminDto planAdminDto;
}
