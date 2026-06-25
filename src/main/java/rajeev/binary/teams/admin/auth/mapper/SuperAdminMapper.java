package rajeev.binary.teams.admin.auth.mapper;


import rajeev.binary.teams.admin.auth.dto.SuperAdminDto;
import rajeev.binary.teams.admin.auth.entity.SuperAdminEntity;

public class SuperAdminMapper {

    /**
     * Converts Entity to DTO using static Builder
     */
    public static SuperAdminDto toDto(SuperAdminEntity entity) {
        if (entity == null) {
            return null;
        }

        return SuperAdminDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .password(entity.getPassword())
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

    /**
     * Converts DTO to Entity using static Builder
     */
    public static SuperAdminEntity toEntity(SuperAdminDto dto) {
        if (dto == null) {
            return null;
        }

        return SuperAdminEntity.builder()
                .id(dto.getId())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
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
}
