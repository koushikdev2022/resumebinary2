package rajeev.binary.teams.form.projection.formdataprojection;

import java.time.LocalDateTime;
import java.util.List;

public interface FormProjection {
    Long getId();
    Long getWorkspaceId();
    String getTitle();
    String getDescription();
    String getPublicSlug();
    Long getStatusId();
    Boolean getIsActive();
    Long getCreatedBy();
    LocalDateTime getPublishedAt();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();

    // Nested Relationship
    List<FormFieldProjection> getFormFields();
}
