package rajeev.binary.teams.organization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.config.JwtUtil;
import rajeev.binary.teams.config.ratelimit.login.LoginRateLimiter;
import rajeev.binary.teams.config.ratelimit.otpratelimit.OtpRateLimiter;
import rajeev.binary.teams.organization.dto.OrganizationDto;
import rajeev.binary.teams.organization.dto.login.LoginDto;
import rajeev.binary.teams.organization.dto.otp.OtpDto;
import rajeev.binary.teams.organization.dto.otp.VerifyOtpDto;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.organization.mapper.OrganizationMapper;
import rajeev.binary.teams.organization.repository.OrganizationRepository;
import rajeev.binary.teams.user.dto.otp.SendOtpDto;
import rajeev.binary.teams.user.helper.UserHelper;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final OtpRateLimiter otpRateLimiter;
    private final LoginRateLimiter loginRateLimiter;
    private final UserHelper userHelper;
    public OrganizationDto createOrganization(OrganizationDto organizationDto) {
         organizationRepository.findByEmail(organizationDto.getEmail()).ifPresent(
                existing -> {
                    throw new RuntimeException("Email already present: " + organizationDto.getEmail());
                }
        );
        String encodedPassword = passwordEncoder.encode(organizationDto.getPassword());
        OrganizationEntity organizationEntityConvertFromDto =  OrganizationMapper.toEntity(organizationDto);
        organizationEntityConvertFromDto.setPassword(encodedPassword);
        organizationEntityConvertFromDto.setIsActive(true);
        var organizationEntity = organizationRepository.save(organizationEntityConvertFromDto);
        return OrganizationMapper.toDto(organizationEntity);
    }
    public String token(OrganizationDto organizationDto){
        return jwtUtil.generateOrganizationToken(organizationDto);
    }

    public OrganizationDto login(LoginDto loginDto){
        var user = organizationRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found " + loginDto.getEmail()));
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        Integer otp = this.generateOtp();
        user.setOtp(otp);
        user.setOtpExpire(java.time.LocalDateTime.now().plusMinutes(5));
        organizationRepository.save(user);
        OrganizationDto organizationDto = OrganizationMapper.toDto(user);
        organizationDto.setOtp(otp);
        return OrganizationMapper.toDto(user);
    }
    public OrganizationDto resend(OtpDto otpDto){
        if (otpRateLimiter.isBlocked(otpDto.getId())) {
            throw new RuntimeException("Please wait 60 seconds before requesting a new OTP.");
        }
        var user = organizationRepository.findById(otpDto.getId())
                .orElseThrow(() -> new RuntimeException("User not found " + otpDto.getId()));
        Integer otp = this.generateOtp();
        user.setOtp(otp);
        user.setOtpExpire(java.time.LocalDateTime.now().plusMinutes(5));
        organizationRepository.save(user);
        OrganizationDto organizationDto = OrganizationMapper.toDto(user);
        organizationDto.setOtp(otp);
        return OrganizationMapper.toDto(user);
    }
    public OrganizationDto verify(VerifyOtpDto verifyOtpDto){
        if (loginRateLimiter.isBlocked(verifyOtpDto.getId())) {
            throw new RuntimeException("Please wait 20 seconds before requesting a new login token.");
        }
        var user = organizationRepository.findById(verifyOtpDto.getId())
                .orElseThrow(() -> new RuntimeException("User not found " + verifyOtpDto.getId()));
        LocalDateTime now = LocalDateTime.now();
        if (user.getOtp() == null || LocalDateTime.now().isAfter(user.getOtpExpire())) {
            throw new RuntimeException("OTP has expired or does not exist");
        }
        if (!user.getOtp().equals(verifyOtpDto.getOtp())) {
            throw new RuntimeException("Invalid OTP");
        }
        return OrganizationMapper.toDto(user);
    }
    public OrganizationDto sendOtp(SendOtpDto sendOtpDto) {
        var org = organizationRepository.findByEmail(sendOtpDto.getEmail())
                .orElseThrow(() -> new RuntimeException("Organization not found: " + sendOtpDto.getEmail()));
        if (otpRateLimiter.isBlocked(org.getId())) {
            throw new RuntimeException("Please wait 60 seconds before requesting a new OTP.");
        }
        Integer otp = this.generateOtp();
        org.setOtp(otp);
        org.setOtpExpire(java.time.LocalDateTime.now().plusMinutes(5));
        organizationRepository.save(org);
        userHelper.sendOtpEmail(sendOtpDto.getEmail(), String.valueOf(otp));
        OrganizationDto dto = OrganizationMapper.toDto(org);
        dto.setOtp(otp);
        return dto;
    }

    private Integer generateOtp() {
        java.security.SecureRandom random = new java.security.SecureRandom();
        int number = random.nextInt(900000) + 100000; // Ensures a range of 100000 to 999999
        return number;
    }
}
