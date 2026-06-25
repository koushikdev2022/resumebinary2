package rajeev.binary.teams.primaryworkspace.projection;

import java.time.LocalDateTime;

public interface PrimaryWorkspaceProjectionDto {
    Long getId();
    Long getOrganizationId();
    Long getWorkspaceId();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
}
