package rajeev.binary.teams.form.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class FormFieldOptionDto {
    private Long id;

    @NotBlank(message="optionLabel is required")
    private String optionLabel;
    private Integer sortOrder;
}
