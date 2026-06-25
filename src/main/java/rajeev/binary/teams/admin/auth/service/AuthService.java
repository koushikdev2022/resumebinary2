package rajeev.binary.teams.admin.auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.admin.auth.dto.LoginDto;
import rajeev.binary.teams.admin.auth.dto.LoginResponseDto;
import rajeev.binary.teams.admin.auth.dto.SuperAdminDto;
import rajeev.binary.teams.admin.auth.entity.SuperAdminEntity;
import rajeev.binary.teams.admin.auth.mapper.SuperAdminMapper;
import rajeev.binary.teams.admin.auth.repository.SuperAdminRepository;
import rajeev.binary.teams.config.JwtUtil;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final SuperAdminRepository superAdminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDto login(LoginDto loginDto){
        Optional<SuperAdminEntity> isEmailPresent = superAdminRepository.findByEmail(loginDto.getEmail());
        if(isEmailPresent.isEmpty()){
            throw new RuntimeException("email not found " + loginDto.getEmail());
        }
        if(isEmailPresent.get().getIsActive().equals(0)){
            throw new RuntimeException("account inactive");
        }
        boolean checkPassword = passwordEncoder.matches(loginDto.getPassword(),isEmailPresent.get().getPassword());
        if(!checkPassword){
            throw new RuntimeException("password wrong" +' '+ loginDto.getPassword());
        }
        SuperAdminDto superAdminDto = SuperAdminMapper.toDto(isEmailPresent.get());
        String token = jwtUtil.generateSuperAdminToken(superAdminDto);
        LoginResponseDto loginResponse = LoginResponseDto.builder()
                .token(token)
                .superAdminDto(superAdminDto)
                .build();
        return loginResponse;
    }
}
