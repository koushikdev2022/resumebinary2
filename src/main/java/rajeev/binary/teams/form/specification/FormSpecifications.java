package rajeev.binary.teams.form.specification;

import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;

import java.util.ArrayList;
import java.util.List;

public class FormSpecifications {

    public static Specification<FormEntity> getFormWithAllDetails(Long workspaceId, Long formId) {
        return (root, query, criteriaBuilder) -> {


//            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
//                Fetch<FormEntity, FormFieldEntity> fieldFetch = root.fetch("formFields", JoinType.LEFT);
//                fieldFetch.fetch("formFieldOptions", JoinType.LEFT);
//                fieldFetch.fetch("formFieldTypeEntity", JoinType.LEFT);
//            }
            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                // 1. Join Fetch the 'ManyToOne' relationship (Field Type)
                // This stops the N+1 for the field type!
                Fetch<FormEntity, FormFieldEntity> fieldFetch = root.fetch("formFields", JoinType.LEFT);
                fieldFetch.fetch("formFieldTypeEntity", JoinType.LEFT);

                // Note: We do NOT fetch 'formFieldOptions' here.
                // We let @Fetch(FetchMode.SUBSELECT) handle that to avoid Cartesian products.
            }

            List<Predicate> predicates = new ArrayList<>();

            if (workspaceId != null) {
                predicates.add(criteriaBuilder.equal(root.get("workspaceId"), workspaceId));
            }

            if (formId != null) {
                predicates.add(criteriaBuilder.equal(root.get("id"), formId));
            }

            // 3. Force distinct results to avoid duplicated form rows caused by the joins
            query.distinct(true);

            // Combine all predicates with an AND
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Specification<FormEntity> getFormWithSlug(String slug) {
        return (root, query, criteriaBuilder) -> {


//            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
//                Fetch<FormEntity, FormFieldEntity> fieldFetch = root.fetch("formFields", JoinType.LEFT);
//                fieldFetch.fetch("formFieldOptions", JoinType.LEFT);
//                fieldFetch.fetch("formFieldTypeEntity", JoinType.LEFT);
//            }
            if (Long.class != query.getResultType() && long.class != query.getResultType()) {
                // 1. Join Fetch the 'ManyToOne' relationship (Field Type)
                // This stops the N+1 for the field type!
                Fetch<FormEntity, FormFieldEntity> fieldFetch = root.fetch("formFields", JoinType.LEFT);
                fieldFetch.fetch("formFieldTypeEntity", JoinType.LEFT);

                // Note: We do NOT fetch 'formFieldOptions' here.
                // We let @Fetch(FetchMode.SUBSELECT) handle that to avoid Cartesian products.
            }

            List<Predicate> predicates = new ArrayList<>();

            if (slug != null) {
                predicates.add(criteriaBuilder.equal(root.get("publicSlug"), slug));
            }




            query.distinct(true);


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
