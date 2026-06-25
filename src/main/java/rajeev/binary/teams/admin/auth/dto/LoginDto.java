package rajeev.binary.teams.admin.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginDto {

    @NotBlank(message= "email must need")
    private String email;
    @NotBlank(message= "email must need")
    private String password;
}
