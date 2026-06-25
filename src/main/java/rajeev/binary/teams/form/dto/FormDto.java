package rajeev.binary.teams.form.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import rajeev.binary.teams.fromsubmit.dto.FormSubmissionDto;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormDto {
    private Long id;

    @NotNull(message="workspaceId is required")
    private Long workspaceId;
    @NotBlank(message="title is required")
    private String title;

    @NotBlank(message="description is required")
    private String description;

    private String publicSlug;
    private Boolean isActive;

    @Valid
    private List<FormFieldDto> fields;

    private List<FormSubmissionDto> submissions;

    private WorkspaceDto workspace;
}
