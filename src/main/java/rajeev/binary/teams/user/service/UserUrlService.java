package rajeev.binary.teams.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.config.JwtUtil;
import rajeev.binary.teams.config.ratelimit.login.LoginRateLimiter;
import rajeev.binary.teams.config.ratelimit.otpratelimit.OtpRateLimiter;
import rajeev.binary.teams.config.ratelimit.user.login.UserLoginRateLimiter;
import rajeev.binary.teams.config.ratelimit.user.otplimit.UserOtpLimit;
import rajeev.binary.teams.organization.dto.OrganizationDto;
import rajeev.binary.teams.organization.dto.login.LoginDto;
import rajeev.binary.teams.organization.dto.otp.OtpDto;
import rajeev.binary.teams.organization.dto.otp.VerifyOtpDto;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.organization.mapper.OrganizationMapper;
import rajeev.binary.teams.organization.repository.OrganizationRepository;
import rajeev.binary.teams.user.dto.UserDto;
import rajeev.binary.teams.user.dto.loginuserdto.LoginUserDto;
import rajeev.binary.teams.user.mapper.UserMapper;
import rajeev.binary.teams.user.repository.UserRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserUrlService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final UserOtpLimit otpRateLimiter;
    private final UserLoginRateLimiter loginRateLimiter;



    public UserDto login(LoginUserDto loginDto){
        var user = userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found " + loginDto.getEmail()));
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        Integer otp = this.generateOtp();
        user.setOtp(otp);
        user.setOtpExpire(java.time.LocalDateTime.now().plusMinutes(5));
        userRepository.save(user);
        UserDto userDto = UserMapper.toDto(user);
        userDto.setOtp(otp);
        return userDto;
    }
    public UserDto resend(OtpDto otpDto){
        if (otpRateLimiter.isBlocked(otpDto.getId())) {
            throw new RuntimeException("Please wait 60 seconds before requesting a new OTP.");
        }
        var user = userRepository.findById(otpDto.getId())
                .orElseThrow(() -> new RuntimeException("User not found " + otpDto.getId()));
        Integer otp = this.generateOtp();
        user.setOtp(otp);
        user.setOtpExpire(java.time.LocalDateTime.now().plusMinutes(5));
        userRepository.save(user);
        UserDto userDto = UserMapper.toDto(user);
        userDto.setOtp(otp);
        return userDto;
    }
    public UserDto verify(VerifyOtpDto verifyOtpDto){
        if (loginRateLimiter.isBlocked(verifyOtpDto.getId())) {
            throw new RuntimeException("Please wait 20 seconds before requesting a new login token.");
        }
        var user = userRepository.findById(verifyOtpDto.getId())
                .orElseThrow(() -> new RuntimeException("User not found " + verifyOtpDto.getId()));
        LocalDateTime now = LocalDateTime.now();
        if (user.getOtp() == null || LocalDateTime.now().isAfter(user.getOtpExpire())) {
            throw new RuntimeException("OTP has expired or does not exist");
        }
        if (!user.getOtp().equals(verifyOtpDto.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }
        return UserMapper.toDto(user);
    }
    private Integer generateOtp() {
        java.security.SecureRandom random = new java.security.SecureRandom();
        int number = random.nextInt(900000) + 100000; // Ensures a range of 100000 to 999999
        return number;
    }

    public String token(UserDto userDto){
        return jwtUtil.generateUserToken(userDto);
    }
}
