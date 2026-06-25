package rajeev.binary.teams.user.dto.otp;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SendOtpDto {

    @NotBlank(message = "email cannot be blank")
    @Email(message = "must be a valid email")
    private String email;
}