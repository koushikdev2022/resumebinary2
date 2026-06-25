package rajeev.binary.teams.user.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String avatar;
    private String oauthProvider;
    private String password;
    private Long statusId;
    private Integer otp;
    private LocalDateTime otpExpire;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Note: OTP and Password are deliberately excluded for security
}