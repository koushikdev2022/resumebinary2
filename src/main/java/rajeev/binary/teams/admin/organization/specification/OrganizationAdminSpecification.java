package rajeev.binary.teams.admin.organization.specification;

import jakarta.persistence.criteria.Fetch;
import jakarta.persistence.criteria.JoinType;
import org.springframework.data.jpa.domain.Specification;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.form.entity.FormFieldOptionEntity;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

public class OrganizationAdminSpecification {

    public static Specification<OrganizationEntity> allSpecification(){
        return(root,query,cb)->{
            if(query.getResultType() != Long.class && query.getResultType() != long.class){
                Fetch<OrganizationEntity, WorkspaceEntity> workspace = root.fetch("workspace", JoinType.LEFT);
                Fetch<WorkspaceEntity, FormEntity> form = workspace.fetch("forms",JoinType.LEFT);
                Fetch<FormEntity, FormFieldEntity> fromField = form.fetch("formFields", JoinType.LEFT);
                Fetch<FormFieldEntity, FormFieldTypeEntity> formFieldTypeEntity= fromField.fetch("formFieldTypeEntity",JoinType.LEFT);
                Fetch<FormFieldEntity, FormFieldOptionEntity> FormFieldOptionEntity= fromField.fetch("formFieldOptions",JoinType.LEFT);
            }
            return cb.conjunction();
        };
    }
}
