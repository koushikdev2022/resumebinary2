package rajeev.binary.teams.admin.auth.dto;


import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuperAdminDto {

    private Long id;
    private String fullName;
    private String email;
    private String password; // Kept for registration/login payloads; can be ignored where not needed
    private String mobile;
    private String avatar;
    private Integer otp;
    private LocalDateTime otpExpire;
    private String oAuth;
    private String oauthProvider;
    private Long statusId;
    private Integer isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}