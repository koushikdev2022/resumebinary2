package rajeev.binary.teams.user.service;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.user.dto.activate.ActivateUserDto;
import rajeev.binary.teams.user.dto.adduser.AddUserDto;
import rajeev.binary.teams.user.dto.otp.SendOtpDto;
import rajeev.binary.teams.user.entity.UserEntity;
import rajeev.binary.teams.user.entity.WorkspaceUserEntity;
import rajeev.binary.teams.user.helper.UserHelper;
import rajeev.binary.teams.user.repository.UserRepository;
import rajeev.binary.teams.user.repository.WorkspaceUserMapperRepository;
import java.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class UserService {

    private static final ConcurrentHashMap<String, OtpEntry> otpStore = new ConcurrentHashMap<>();
    private static final SecureRandom secureRandom = new SecureRandom();

    private static class OtpEntry {
        final String otp;
        final Instant expiryTime;
        final Instant lastSentTime;

        OtpEntry(String otp, Instant expiryTime, Instant lastSentTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
            this.lastSentTime = lastSentTime;
        }
    }

    private final PasswordEncoder passwordEncoder;
    @Value("${urls.baseUrl}")
    private String baseUrl;

    private final UserRepository userRepository;
    private final WorkspaceUserMapperRepository workspaceUserMapperRepository;
    private final UserHelper userHelper;
    public String addUser(AddUserDto addUserDto) {
        Optional<UserEntity> userEntityMatched = userRepository.findByEmail(addUserDto.getEmail());
        if (userEntityMatched.isPresent()) {
             workspaceUserMapperRepository.findByWorkspaceIdAndUserId(addUserDto.getWorkspaceId(),addUserDto.getRoleId()).ifPresent(exist->{
                throw new RuntimeException("User already mapped with the same workspace");
            });
            WorkspaceUserEntity  workspaceUserEntity = WorkspaceUserEntity.builder()
                    .userId(userEntityMatched.get().getId())
                    .workspaceId(addUserDto.getWorkspaceId())
                    .status(true)
                    .roleId(addUserDto.getRoleId())
                    .build();
            workspaceUserMapperRepository.save(workspaceUserEntity);
            String email = addUserDto.getEmail();
            String encodedEmail = Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(email.getBytes(StandardCharsets.UTF_8));
            String inviteLink = baseUrl + "/profile/activate?token=" +encodedEmail;
            userHelper.sendUserInvitationEmail(
                    addUserDto.getEmail(),
                    "Mile Workspace",
                    inviteLink
            );
        }else{
            UserEntity userEntity = UserEntity.builder().email(addUserDto.getEmail()).isActive(false).build();
            UserEntity saveData = userRepository.save(userEntity);
            WorkspaceUserEntity  workspaceUserEntity = WorkspaceUserEntity.builder()
                                                        .userId(saveData.getId())
                                                        .workspaceId(addUserDto.getWorkspaceId())
                                                        .roleId(addUserDto.getRoleId())
                                                        .status(true)
                                                        .build();
            workspaceUserMapperRepository.save(workspaceUserEntity);
            String email = addUserDto.getEmail();
            String encodedEmail = Base64.getUrlEncoder()
                    .withoutPadding()
                    .encodeToString(email.getBytes(StandardCharsets.UTF_8));
            String inviteLink = baseUrl + "/profile/activate?token=" +encodedEmail;
            userHelper.sendUserInvitationEmail(
                    addUserDto.getEmail(),
                    "Mile Workspace",
                    inviteLink
            );
        }
        return "invited";
    }

    public void activateUserAccount(ActivateUserDto dto) {

        UserEntity user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found in our records."));


        user.setFullName(dto.getFullName());
        user.setMobile(dto.getMobile());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setIsActive(true);

        userRepository.save(user);
    }

    public Map<String, String> sendOtp(SendOtpDto dto) {
        String email = dto.getEmail();
        Instant now = Instant.now();

        OtpEntry existing = otpStore.get(email);
        if (existing != null && existing.lastSentTime.plusSeconds(60).isAfter(now)) {
            long secondsLeft = 60 - Duration.between(existing.lastSentTime, now).getSeconds();
            throw new RuntimeException("Please wait " + secondsLeft + " second(s) before requesting a new OTP.");
        }

        String otp = String.format("%06d", secureRandom.nextInt(1_000_000));
        otpStore.put(email, new OtpEntry(otp, now.plusSeconds(300), now));

        userHelper.sendOtpEmail(email, otp);
        Map<String, String> result = new HashMap<>();
        result.put("message", "OTP sent successfully to " + email);
        result.put("otp", otp);
        return result;
    }
}
