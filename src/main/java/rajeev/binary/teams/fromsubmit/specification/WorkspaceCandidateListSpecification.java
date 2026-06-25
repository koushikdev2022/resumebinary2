package rajeev.binary.teams.fromsubmit.specification;

import jakarta.persistence.Query;
import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.form.entity.FormFieldOptionEntity;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;
import rajeev.binary.teams.fromsubmit.dto.CandidateSearchDto;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionAnswerEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.criteria.Predicate;

public class WorkspaceCandidateListSpecification {

    public static Specification<CandidateEntity> findAllDataWorksSpace(CandidateSearchDto candidateSearchDto){


        return (root,query,criteriaBuilder)->{
            Join<CandidateEntity, FormSubmissionEntity> formSubmissionEntityJoin = root.join("submissions", JoinType.INNER);
            Join<FormSubmissionEntity, FormEntity> form = formSubmissionEntityJoin.join("form", JoinType.INNER);
            Join<FormSubmissionEntity, FormSubmissionAnswerEntity> formSubmissionAns= formSubmissionEntityJoin.join("formSubmissionAnswer", JoinType.LEFT);
            Join<FormEntity, WorkspaceEntity> workspace = form.join("workspace", JoinType.INNER);
            Join<FormEntity, FormFieldEntity> formFieldEntityJoin = form.join("formFields", JoinType.LEFT);
            Join<FormFieldEntity, FormFieldOptionEntity> fromFieldOption=formFieldEntityJoin.join("formFieldOptions", JoinType.LEFT);
            Join<FormFieldEntity, FormFieldTypeEntity> fromFieldType=formFieldEntityJoin.join("formFieldTypeEntity", JoinType.LEFT);
            List<Predicate> predicates = new ArrayList<>();

            if (Long.class != query.getResultType() && long.class != query.getResultType()) {

                Fetch<CandidateEntity, FormSubmissionEntity> submissionsFetch = root.fetch("submissions", JoinType.INNER);

                Fetch<FormSubmissionEntity, FormEntity> formFetch = submissionsFetch.fetch("form", JoinType.INNER);

                formFetch.fetch("workspace", JoinType.INNER);
                Fetch<FormEntity, FormFieldEntity> formFieldEntityFetch = formFetch.fetch("formFields", JoinType.LEFT);
                Fetch<FormSubmissionEntity, FormSubmissionAnswerEntity> formSubmissionAnsFetch= submissionsFetch.fetch("formSubmissionAnswer", JoinType.LEFT);
                Fetch<FormFieldEntity, FormFieldOptionEntity> fromFieldOptionFetch = formFieldEntityFetch.fetch("formFieldOptions", JoinType.LEFT);
                Fetch<FormFieldEntity, FormFieldTypeEntity> fromFieldTypeFetch = formFieldEntityFetch.fetch("formFieldTypeEntity", JoinType.LEFT);
                // Make sure this matches your Java property name!
            }
            if(candidateSearchDto.getCandidateId() != null){
                predicates.add(criteriaBuilder.equal(root.get("id"),candidateSearchDto.getCandidateId()));
            }
            if(candidateSearchDto.getFormId() != null){
                predicates.add(criteriaBuilder.equal(form.get("id"),candidateSearchDto.getFormId()));
            }
            if(candidateSearchDto.getWorkspaceId() != null){
                predicates.add(criteriaBuilder.equal(workspace.get("id"),candidateSearchDto.getWorkspaceId()));
            }
            if(candidateSearchDto.getStartDate() != null || candidateSearchDto.getEndDate() != null){
                if(candidateSearchDto.getStartDate() != null &&  candidateSearchDto.getEndDate() == null){
                    predicates.add(criteriaBuilder.greaterThanOrEqualTo(formSubmissionEntityJoin.get("createdAt"),candidateSearchDto.getStartDate()));
                }else if(candidateSearchDto.getStartDate() == null &&  candidateSearchDto.getEndDate() != null){
                    predicates.add(criteriaBuilder.lessThanOrEqualTo(formSubmissionEntityJoin.get("createdAt"),candidateSearchDto.getEndDate()));
                }else if(candidateSearchDto.getStartDate() != null &&  candidateSearchDto.getEndDate() != null){
                    predicates.add(criteriaBuilder.between(formSubmissionEntityJoin.get("createdAt"),candidateSearchDto.getStartDate(),candidateSearchDto.getEndDate()));
                }
            }
            query.distinct(true);
            return  criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
