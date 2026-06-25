package rajeev.binary.teams.organization.mapper;

import rajeev.binary.teams.organization.dto.OrganizationDto;
import rajeev.binary.teams.organization.entity.OrganizationEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class OrganizationMapper {

    // Prevent instantiation
    private OrganizationMapper() {}

    // 1. Entity -> DTO
    public static OrganizationDto toDto(OrganizationEntity entity) {
        if (entity == null) {
            return null;
        }

        return OrganizationDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .logoUrl(entity.getLogoUrl())
                .password(entity.getPassword()) // Usually we don't return password in DTO, but mapping it as requested
                .mobile(entity.getMobile())
                .avatar(entity.getAvatar())
                .otp(entity.getOtp())
                .otpExpire(entity.getOtpExpire())
                .oAuth(entity.getOAuth())
                .oauthProvider(entity.getOauthProvider())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    // 2. DTO -> Entity
    public static OrganizationEntity toEntity(OrganizationDto dto) {
        if (dto == null) {
            return null;
        }

        return OrganizationEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .logoUrl(dto.getLogoUrl())
                .password(dto.getPassword())
                .mobile(dto.getMobile())
                .avatar(dto.getAvatar())
                .otp(dto.getOtp())
                .otpExpire(dto.getOtpExpire())
                .oAuth(dto.getOAuth())
                .oauthProvider(dto.getOauthProvider())
                .statusId(dto.getStatusId())
                .isActive(dto.getIsActive())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    // 3. List<Entity> -> List<DTO>
    public static List<OrganizationDto> toDtoList(List<OrganizationEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(OrganizationMapper::toDto)
                .collect(Collectors.toList());
    }

    // 4. List<DTO> -> List<Entity>
    public static List<OrganizationEntity> toEntityList(List<OrganizationDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }
        return dtos.stream()
                .map(OrganizationMapper::toEntity)
                .collect(Collectors.toList());
    }
}