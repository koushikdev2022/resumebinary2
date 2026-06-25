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
public class FormFieldAdminDto {
    private Long id;

    private Long formId;

    private Long fieldTypeId;

    @NotBlank(message = "Label is required")
    private String label;

    private String placeholder;

    private String helpText;

    private Boolean isRequired;

    private Boolean isSearchable;

    private Integer sortOrder;

    private String image;

    private Long statusId;

    private Boolean isActive;

    private LocalDateTime createdAt;

    private Set<FormFieldOptionAdminDto> formFieldOptions;

    private String fieldType;
}
