package rajeev.binary.teams.user.mapper;

import rajeev.binary.teams.user.dto.UserDto;
import rajeev.binary.teams.user.entity.UserEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class UserMapper {

    // Prevent instantiation
    private UserMapper() {}

    // -------------------------------------------------------------------------
    // Single Object Mappers
    // -------------------------------------------------------------------------

    public static UserDto toDto(UserEntity user) {
        if (user == null) {
            return null;
        }

        return UserDto.builder()
                .id(user.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .avatar(user.getAvatar())
                .oauthProvider(user.getOauthProvider())
                .statusId(user.getStatusId())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

    public static UserEntity toEntity(UserDto dto) {
        if (dto == null) {
            return null;
        }

        return UserEntity.builder()
                .id(dto.getId())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .mobile(dto.getMobile())
                .avatar(dto.getAvatar())
                .oauthProvider(dto.getOauthProvider())
                .statusId(dto.getStatusId())
                .isActive(dto.getIsActive())
                .build();
    }

    // -------------------------------------------------------------------------
    // List Mappers
    // -------------------------------------------------------------------------

    /**
     * Converts a List of UserEntities to a List of UserDtos
     */
    public static List<UserDto> toDtoList(List<UserEntity> userEntities) {
        if (userEntities == null || userEntities.isEmpty()) {
            return Collections.emptyList();
        }

        return userEntities.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Converts a List of UserDtos to a List of UserEntities
     */
    public static List<UserEntity> toEntityList(List<UserDto> userDtos) {
        if (userDtos == null || userDtos.isEmpty()) {
            return Collections.emptyList();
        }

        return userDtos.stream()
                .map(UserMapper::toEntity)
                .collect(Collectors.toList());
    }
}