package rajeev.binary.teams.admin.organization.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkspaceAdminDto {
    private Long id;

    @NotNull(message = "Organization ID is required")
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

    private Set<FormAdminDto> forms;
}
