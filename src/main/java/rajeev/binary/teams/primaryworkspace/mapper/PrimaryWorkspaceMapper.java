package rajeev.binary.teams.primaryworkspace.mapper;

import rajeev.binary.teams.primaryworkspace.dto.PrimaryWorkspaceDto;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;
import rajeev.binary.teams.primaryworkspace.projection.PrimaryWorkspaceProjectionDto;

public class PrimaryWorkspaceMapper {

    private PrimaryWorkspaceMapper() {}

    public static PrimaryWorkspaceDto toDto(PrimaryWorkspaceEntity entity){
        return PrimaryWorkspaceDto.builder()
                .workspaceId(entity.getWorkspaceId())
                .organizationId(entity.getOrganizationId())
                .isActive(entity.getIsActive())
                .build();

    }
    public static PrimaryWorkspaceDto mapToPrimaryDto(PrimaryWorkspaceProjectionDto projection) {
        if (projection == null) {
            return null;
        }

        return PrimaryWorkspaceDto.builder()
                .id(projection.getId())
                .organizationId(projection.getOrganizationId())
                .workspaceId(projection.getWorkspaceId())
                .isActive(projection.getIsActive())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .build();
    }
}
