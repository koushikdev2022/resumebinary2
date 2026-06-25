package rajeev.binary.teams.form.projection.formdataprojection;


import java.time.LocalDateTime;

public interface FormFieldOptionProjection {
    Long getId();
    Long getFieldId();
    String getOptionLabel();
    Integer getSortOrder();
    Long getStatusId();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
}
