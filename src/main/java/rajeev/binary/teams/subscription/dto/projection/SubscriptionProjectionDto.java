package rajeev.binary.teams.subscription.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface SubscriptionProjectionDto {
    Long getId();
    Long getOrganizationId();
    Long getPlanId();
    String getRazorpaySubscriptionId();
    String getRazorpayPaymentId();
    String getRazorpayOrderId();
    String getStatus();
    LocalDateTime getStartDate();
    LocalDateTime getEndDate();
    LocalDateTime getTrialEndDate();
    LocalDateTime getCancelledAt();
    BigDecimal getAmount();
    String getCurrency();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
}
