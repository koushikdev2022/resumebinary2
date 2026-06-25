package rajeev.binary.teams.admin.plan.specification;

import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.plan.entity.PlanEntity;

public class PlanAdminSpecification {
        public static Specification<PlanEntity> price(){
            return(root,query,cb)->{
                if(query.getResultType() != Long.class && query.getResultType() != long.class){
                    root.fetch("planAccess", JoinType.LEFT);
                    query.orderBy(cb.desc(root.get("createdAt")));
                }
                return cb.conjunction();
            };
        }
}
