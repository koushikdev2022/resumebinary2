package rajeev.binary.teams.form.projection.formdataprojection;

import java.time.LocalDateTime;
import java.util.List;

public interface FormFieldProjection {
    Long getId();
    Long getFormId();
    Long getFieldTypeId();
    String getLabel();
    String getPlaceholder();
    String getImage();
    String getHelpText();
    Boolean getIsRequired();
    Boolean getIsSearchable();
    Integer getSortOrder();
    Long getStatusId();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();

    // Nested Relationships
    List<FormFieldOptionProjection> getFormFieldOptions();
    FormFieldTypeProjection getFormFieldTypeEntity();
}
