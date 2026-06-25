package rajeev.binary.teams.user.dto.activate;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivateUserDto {

    @NotBlank(message="name is required")
    private String fullName;
    private String email;
    private String mobile;

    @NotBlank(message="password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must contain at least 1 uppercase letter, 1 lowercase letter, 1 special character, and be 8+ chars long")
    private String password;
}
