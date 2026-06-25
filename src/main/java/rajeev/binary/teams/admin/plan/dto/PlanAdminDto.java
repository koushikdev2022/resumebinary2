package rajeev.binary.teams.admin.plan.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import rajeev.binary.teams.plan.dto.PlanAccessDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlanAdminDto {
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
    private PlanAdminAccessDto planAdminAccess;
}
