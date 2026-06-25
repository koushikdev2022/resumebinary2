package rajeev.binary.teams.workspace.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import rajeev.binary.teams.form.dto.FormDto;
import rajeev.binary.teams.primaryworkspace.dto.PrimaryWorkspaceDto;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkspaceDto {

    private Long id;

    // Organization ID is usually required to create a workspace
    private Long organizationId;

    @NotBlank(message = "Workspace name is required")
    private String name;

    private String description;

    private String publicUrl;

    private Long statusId;

    private Boolean isActive;

    private Long createdBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private List<FormDto> formDto;

    private PrimaryWorkspaceDto primaryWorkspaceDto;
}
