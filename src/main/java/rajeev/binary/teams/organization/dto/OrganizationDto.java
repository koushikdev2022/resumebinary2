package rajeev.binary.teams.organization.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrganizationDto {
    private Long id;

    @NotBlank(message="name is required")
    private String name;

    @NotBlank(message="email is required")
    @Email(message = "Must be a valid email address")
    private String email;

    private String logoUrl;

    @NotBlank(message="password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
            message = "Password must contain at least 1 uppercase letter, 1 lowercase letter, 1 special character, and be 8+ chars long")
    private String password;

    private String mobile;

    private String avatar;

    private Integer otp;

    private LocalDateTime otpExpire;

    private String oAuth;

    private String oauthProvider;

    private Long statusId;

    private Boolean isActive;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
