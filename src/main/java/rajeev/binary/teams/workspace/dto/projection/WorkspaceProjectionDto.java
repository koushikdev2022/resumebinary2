package rajeev.binary.teams.workspace.dto.projection;

import org.springframework.beans.factory.annotation.Value;
import rajeev.binary.teams.primaryworkspace.projection.PrimaryWorkspaceProjectionDto;

import java.time.LocalDateTime;

public interface WorkspaceProjectionDto {
    Long getId();
    Long getOrganizationId();
    String getName();
    String getDescription();
    String getPublicUrl();
    Long getStatusId();
    Long getCreatedBy();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();


    PrimaryWorkspaceProjectionDto getPrimaryWorkspaceEntity();;
}