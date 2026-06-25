package rajeev.binary.teams.plan.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "plans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "billing_cycle")
    private String billingCycle;

    private String currency;

    @Column(name = "razorpay_plan_id")
    private String razorpayPlanId;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "plan", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PlanAccessEntity planAccess;

    @OneToMany(mappedBy = "plan",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<SubscriptionEntity> subscription;
}
