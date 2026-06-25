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
public class FormAdminDto {
    private Long id;

    private Long workspaceId;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private String publicSlug;

    private Long statusId;

    private String image;

    private Boolean isActive;

    private Long createdBy;

    private LocalDateTime publishedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Relational DTO sets to prevent loading deep Entity structures
    private Set<FormFieldAdminDto> formFields;
    private Set<FormSubmissionAdminDto> formSubmissions;
}
