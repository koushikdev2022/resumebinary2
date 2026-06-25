package rajeev.binary.teams.fromsubmit.specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.util.ArrayList;
import java.util.List;

public class WorkspaceSpecification {

    @SuppressWarnings("unchecked")
    public static Specification<WorkspaceEntity> workspaceCandidateListSpecification(Long id) {
        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (Long.class != query.getResultType() && Long.class != query.getResultType()) {

                Join<WorkspaceEntity, FormEntity> formJoin =
                        (Join<WorkspaceEntity, FormEntity>) (Join<?, ?>) root.fetch("forms", JoinType.LEFT);

                Join<FormEntity, FormSubmissionEntity> submissionJoin =
                        (Join<FormEntity, FormSubmissionEntity>) (Join<?, ?>) formJoin.fetch("formSubmissions", JoinType.LEFT);

                Join<FormSubmissionEntity, CandidateEntity> candidateJoin =
                        (Join<FormSubmissionEntity, CandidateEntity>) (Join<?, ?>) submissionJoin.fetch("candidate", JoinType.LEFT);

                query.distinct(true);
            }

            predicates.add(criteriaBuilder.equal(root.get("id"), id));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
