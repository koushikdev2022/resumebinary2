package rajeev.binary.teams.userrole.mapper;


import rajeev.binary.teams.userrole.dto.MasterUserRoleDto;
import rajeev.binary.teams.userrole.entity.MasterUserRoleEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class MasterUserRoleMapper {

    private MasterUserRoleMapper() {}

    // 1. Entity to DTO
    public static MasterUserRoleDto toDto(MasterUserRoleEntity entity) {
        if (entity == null) return null;

        return MasterUserRoleDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    // 2. DTO to Entity
    public static MasterUserRoleEntity toEntity(MasterUserRoleDto dto) {
        if (dto == null) return null;

        return MasterUserRoleEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .code(dto.getCode())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .createdAt(dto.getCreatedAt())
                .build();
    }

    // 3. List Mappings
    public static List<MasterUserRoleDto> toDtoList(List<MasterUserRoleEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream()
                .map(MasterUserRoleMapper::toDto)
                .collect(Collectors.toList());
    }
}