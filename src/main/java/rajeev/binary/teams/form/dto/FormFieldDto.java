package rajeev.binary.teams.form.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormFieldDto {
    private Long id;

    @NotNull(message="fieldTypeId is required")
    private Long fieldTypeId;

    @NotBlank(message="label is required")
    private String label;


    private String placeholder;

    private String image;

    @NotNull(message="isRequired is required")
    private Boolean isRequired;

    private Integer sortOrder;

    @Valid
    private List<FormFieldOptionDto> options;

    private FormFieldTypeDto formFieldType;
}
