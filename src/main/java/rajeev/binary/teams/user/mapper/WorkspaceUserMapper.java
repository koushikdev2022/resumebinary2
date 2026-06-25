package rajeev.binary.teams.user.mapper;

import rajeev.binary.teams.user.dto.WorkspaceUserDto;
import rajeev.binary.teams.user.entity.WorkspaceUserEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WorkspaceUserMapper {

    // Prevent instantiation
    private WorkspaceUserMapper() {}

    // -------------------------------------------------------------------------
    // Single Object Mappers
    // -------------------------------------------------------------------------

    public static WorkspaceUserDto toDto(WorkspaceUserEntity entity) {
        if (entity == null) {
            return null;
        }

        return WorkspaceUserDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .userId(entity.getUserId())
                .roleId(entity.getRoleId())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static WorkspaceUserEntity toEntity(WorkspaceUserDto dto) {
        if (dto == null) {
            return null;
        }

        return WorkspaceUserEntity.builder()
                .id(dto.getId())
                .workspaceId(dto.getWorkspaceId())
                .userId(dto.getUserId())
                .roleId(dto.getRoleId())
                .status(dto.getStatus())
                // Do not map createdAt/updatedAt here; let DB/JPA handle it
                .build();
    }

    // -------------------------------------------------------------------------
    // List Mappers
    // -------------------------------------------------------------------------

    public static List<WorkspaceUserDto> toDtoList(List<WorkspaceUserEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(WorkspaceUserMapper::toDto)
                .collect(Collectors.toList());
    }

    public static List<WorkspaceUserEntity> toEntityList(List<WorkspaceUserDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }
        return dtos.stream()
                .map(WorkspaceUserMapper::toEntity)
                .collect(Collectors.toList());
    }
}