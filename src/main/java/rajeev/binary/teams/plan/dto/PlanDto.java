package rajeev.binary.teams.plan.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlanDto {

    private Long id;
    private String name;
    private String code;
    private BigDecimal price;
    private String billingCycle;
    private String currency;
    private String razorpayPlanId;
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private PlanAccessDto planAccess;
}
