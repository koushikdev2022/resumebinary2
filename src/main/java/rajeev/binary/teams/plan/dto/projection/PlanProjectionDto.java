package rajeev.binary.teams.plan.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PlanProjectionDto {
    Long getId();
    String getName();
    String getCode();
    BigDecimal getPrice();
    String getBillingCycle();
    String getCurrency();
    String getRazorpayPlanId();
    String getDescription();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
    PlanAccessProjectionDto getPlanAccess();
}
