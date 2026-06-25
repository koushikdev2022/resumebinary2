package rajeev.binary.teams.admin.subscription.specification;

import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.plan.entity.PlanAccessEntity;
import rajeev.binary.teams.plan.entity.PlanEntity;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

public class SubscriptionAdminSpecification {

    public static Specification<SubscriptionEntity> subscription(Long id){
            return (root,query,cb)->{
                if(query.getResultType() != Long.class && query.getResultType() != long.class ){
                    Fetch<SubscriptionEntity, PlanEntity> plan = root.fetch("plan", JoinType.LEFT);
                    Fetch<PlanEntity, PlanAccessEntity> planAccess = plan.fetch("planAccess",JoinType.LEFT);
                    query.orderBy(cb.desc(root.get("createdAt")));
                }
                if (id != null) {
                    return cb.equal(root.get("organizationId"), id);
                }
                return cb.conjunction();
            };
    }
}
