package rajeev.binary.teams.form.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormFieldTypeDto {
    private Long id;
    private String name;
    private String code;
    private Boolean isActive;
}
