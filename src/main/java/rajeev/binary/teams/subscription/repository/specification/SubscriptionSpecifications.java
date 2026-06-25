package rajeev.binary.teams.subscription.repository.specification;

import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

public class SubscriptionSpecifications {

    public static Specification<SubscriptionEntity> hasOrganizationId(Long organizationId) {
        return (root, query, cb) -> {
            query.orderBy(cb.desc(root.get("id")));
            return cb.equal(root.get("organizationId"), organizationId);
        };
    }

    public static Specification<SubscriptionEntity> isActive() {
        return (root, query, cb) -> cb.equal(root.get("status"), "active");
    }
}
