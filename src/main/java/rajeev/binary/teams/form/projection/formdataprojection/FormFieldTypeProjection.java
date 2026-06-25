package rajeev.binary.teams.form.projection.formdataprojection;



import java.time.LocalDateTime;

public interface FormFieldTypeProjection {
    Long getId();
    String getName();
    String getCode();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
}
