package rajeev.binary.teams.organization.dto.otp;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VerifyOtpDto {

    @NotNull(message="id is required")
    private Long id;

    @NotNull(message="otp is required")
    private Integer otp;
}
