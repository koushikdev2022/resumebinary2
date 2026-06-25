package rajeev.binary.teams.workspace.repository.specification;

import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

public class WorkspaceSpecifications {
    public static Specification<WorkspaceEntity> hasOrganizationId(Long id) {
        return (root, query, cb) -> {
            // 1. Add the sorting logic
            query.orderBy(cb.desc(root.get("id")));

            // 2. Return the where clause
            return cb.equal(root.get("organizationId"), id);
        };
    }
}
