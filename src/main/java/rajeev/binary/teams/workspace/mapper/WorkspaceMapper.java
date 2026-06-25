package rajeev.binary.teams.workspace.mapper;


import rajeev.binary.teams.form.mapper.FormMapper;
import rajeev.binary.teams.primaryworkspace.mapper.PrimaryWorkspaceMapper;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;
import rajeev.binary.teams.workspace.dto.projection.WorkspaceProjectionDto;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WorkspaceMapper {

    // Private constructor to hide the implicit public one
    private WorkspaceMapper() {}

    // 1. Entity -> DTO
    public static WorkspaceDto toDto(WorkspaceEntity entity) {
        if (entity == null) {
            return null;
        }

        return WorkspaceDto.builder()
                .id(entity.getId())
                .organizationId(entity.getOrganizationId())
                .name(entity.getName())
                .description(entity.getDescription())
                .publicUrl(entity.getPublicUrl())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static WorkspaceDto toDtoCandidate(WorkspaceEntity entity) {
        if (entity == null) {
            return null;
        }

        return WorkspaceDto.builder()
                .id(entity.getId())
                .organizationId(entity.getOrganizationId())
                .name(entity.getName())
                .description(entity.getDescription())
                .publicUrl(entity.getPublicUrl())
                .formDto(entity.getForms() != null ?entity.getForms().stream().map(FormMapper::toDtoCandidateList).toList():Collections.emptyList())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    // 2. DTO -> Entity
    public static WorkspaceEntity toEntity(WorkspaceDto dto) {
        if (dto == null) {
            return null;
        }

        return WorkspaceEntity.builder()
                .id(dto.getId())
                .organizationId(dto.getOrganizationId())
                .name(dto.getName())
                .description(dto.getDescription())
                .publicUrl(dto.getPublicUrl())
                .statusId(dto.getStatusId())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true) // Default to true if null
                .createdBy(dto.getCreatedBy())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    // 3. List<Entity> -> List<DTO>
    public static List<WorkspaceDto> toDtoList(List<WorkspaceEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }
        return entities.stream()
                .map(WorkspaceMapper::toDto)
                .collect(Collectors.toList());
    }

    // 4. List<DTO> -> List<Entity>
    public static List<WorkspaceEntity> toEntityList(List<WorkspaceDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }
        return dtos.stream()
                .map(WorkspaceMapper::toEntity)
                .collect(Collectors.toList());
    }

    // Add this to your WorkspaceMapper class

    public static WorkspaceDto fromProjection(WorkspaceProjectionDto projection) {
        if (projection == null) return null;

        return WorkspaceDto.builder()
                .id(projection.getId())
                .organizationId(projection.getOrganizationId())
                .name(projection.getName())
                .description(projection.getDescription())
                .publicUrl(projection.getPublicUrl())
                .statusId(projection.getStatusId())
                .createdBy(projection.getCreatedBy())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .primaryWorkspaceDto(PrimaryWorkspaceMapper.mapToPrimaryDto(projection.getPrimaryWorkspaceEntity()))
                .build();
    }

    public static List<WorkspaceDto> projectionToDtoList(List<WorkspaceProjectionDto> projections) {
        if (projections == null || projections.isEmpty()) return Collections.emptyList();
        return projections.stream()
                .map(WorkspaceMapper::fromProjection)
                .collect(Collectors.toList());
    }
}