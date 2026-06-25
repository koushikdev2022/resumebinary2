package rajeev.binary.teams.admin.organization.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormFieldOptionAdminDto {
    private Long id;

    private Long fieldId;

    @NotBlank(message = "Option label is required")
    private String optionLabel;

    private Integer sortOrder;

    private Long statusId;

    private Boolean isActive;

    private LocalDateTime createdAt;
}