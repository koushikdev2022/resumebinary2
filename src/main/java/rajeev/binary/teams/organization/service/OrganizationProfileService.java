package rajeev.binary.teams.organization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.organization.dto.OrganizationDto;
import rajeev.binary.teams.organization.dto.OrganizationProfileDto;
import rajeev.binary.teams.organization.mapper.OrganizationMapper;
import rajeev.binary.teams.organization.repository.OrganizationRepository;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrganizationProfileService {

    private final OrganizationRepository organizationRepository;

    private static final List<String> ALLOWED_TYPES = List.of("image/jpeg", "image/png", "image/webp");

    public OrganizationDto getProfile(Long id) {
        var org = organizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found"));
        OrganizationDto dto = OrganizationMapper.toDto(org);
        dto.setPassword(null);
        dto.setOtp(null);
        dto.setOtpExpire(null);
        return dto;
    }

    public OrganizationDto updateProfile(Long id, OrganizationProfileDto profileDto) {
        var org = organizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found"));
        if (profileDto.getName() != null && !profileDto.getName().isBlank()) {
            org.setName(profileDto.getName());
        }
        if (profileDto.getMobile() != null && !profileDto.getMobile().isBlank()) {
            org.setMobile(profileDto.getMobile());
        }
        var saved = organizationRepository.save(org);
        OrganizationDto dto = OrganizationMapper.toDto(saved);
        dto.setPassword(null);
        dto.setOtp(null);
        dto.setOtpExpire(null);
        return dto;
    }

    public OrganizationDto uploadAvatar(Long id, MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is required");
        }
        if (!ALLOWED_TYPES.contains(file.getContentType())) {
            throw new RuntimeException("Only JPEG, PNG, and WebP images are allowed");
        }

        var org = organizationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        String uploadDir = "public/uploads/organization/";
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String original = file.getOriginalFilename();
        String ext = (original != null && original.contains("."))
                ? original.substring(original.lastIndexOf("."))
                : ".jpg";
        String filename = UUID.randomUUID() + ext;
        Path path = Paths.get(uploadDir + filename);
        Files.write(path, file.getBytes());

        org.setAvatar("/public/uploads/organization/" + filename);
        var saved = organizationRepository.save(org);
        OrganizationDto dto = OrganizationMapper.toDto(saved);
        dto.setPassword(null);
        dto.setOtp(null);
        dto.setOtpExpire(null);
        return dto;
    }
}