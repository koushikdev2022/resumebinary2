package rajeev.binary.teams.plan.repository.specification;

import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.plan.entity.PlanEntity;

public class PlanSpecifications {

    public static Specification<PlanEntity> isActive() {
        return (root, query, cb) -> {
            query.orderBy(cb.asc(root.get("price")));
            return cb.equal(root.get("isActive"), true);
        };
    }
}
