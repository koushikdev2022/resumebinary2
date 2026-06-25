package rajeev.binary.teams.fromsubmit.specification;


import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionAnswerEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;

import java.util.ArrayList;
import java.util.List;

public class FormSubmissionSpecification {

    public static Specification<FormSubmissionEntity> getFormWithAllDetails(String email, Long formId) {
        return (root, query, criteriaBuilder) -> {
            Join<FormSubmissionEntity, CandidateEntity> candidateJoin;
            List<Predicate> predicates = new ArrayList<>();


            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                candidateJoin = (Join<FormSubmissionEntity, CandidateEntity>) root.<FormSubmissionEntity, CandidateEntity>fetch("candidate", JoinType.INNER);
                Join <FormSubmissionEntity, FormSubmissionAnswerEntity>ansJoin =(Join<FormSubmissionEntity, FormSubmissionAnswerEntity>) root.<FormSubmissionEntity, FormSubmissionAnswerEntity>fetch("formSubmissionAnswer",JoinType.LEFT);
            } else {
                candidateJoin = root.join("candidate", JoinType.INNER);
                Join <FormSubmissionEntity, FormSubmissionAnswerEntity>ansJoin = root.join("formSubmissionAnswer", JoinType.INNER);
            }

            // 2. Add conditions OUTSIDE the if-block so both the Count and Select queries are filtered properly
            predicates.add(criteriaBuilder.equal(root.get("formId"), formId));
            predicates.add(criteriaBuilder.equal(candidateJoin.get("email"), email));

            query.distinct(true);

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
