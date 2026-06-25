package rajeev.binary.teams.form.mapper;



import rajeev.binary.teams.form.dto.FormDto;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.projection.formdataprojection.FormProjection;
import rajeev.binary.teams.fromsubmit.mapper.FormSubmissionMapper;
import rajeev.binary.teams.user.mapper.WorkspaceUserMapper;
import rajeev.binary.teams.workspace.mapper.WorkspaceMapper;

import java.util.Collections;

public class FormMapper {

    public static FormDto toDto(FormEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .publicSlug(entity.getPublicSlug())
                .isActive(entity.getIsActive())
                // If you add the List<FormFieldEntity> back to FormEntity, map it here:
                // .fields(entity.getFields().stream().map(FormFieldMapper::toDto).toList())
                .fields(Collections.emptyList())
                .build();
    }

    public static FormDto toDtoCandidate(FormEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .publicSlug(entity.getPublicSlug())
                .isActive(entity.getIsActive())
                // If you add the List<FormFieldEntity> back to FormEntity, map it here:
                .fields(entity.getFormFields() != null?entity.getFormFields().stream().map(FormFieldMapper::toDtoCandidate).toList():Collections.emptyList())
                .workspace(entity.getWorkspace() != null? WorkspaceMapper.toDto(entity.getWorkspace()) : null)
                .build();
    }

    public static FormDto toDtoCandidateList(FormEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .publicSlug(entity.getPublicSlug())
                .isActive(entity.getIsActive())
                .submissions(entity.getFormSubmissions() != null ? entity.getFormSubmissions().stream().map(FormSubmissionMapper::toDtoCandidate).toList():Collections.emptyList())
                // If you add the List<FormFieldEntity> back to FormEntity, map it here:
                .fields(entity.getFormFields() != null?entity.getFormFields().stream().map(FormFieldMapper::toDtoCandidate).toList():Collections.emptyList())
                .workspace(entity.getWorkspace() != null? WorkspaceMapper.toDto(entity.getWorkspace()) : null)
                .build();
    }

    public static FormEntity toEntity(FormDto dto) {
        if (dto == null) {
            return null;
        }

        return FormEntity.builder()
                .id(dto.getId())
                .workspaceId(dto.getWorkspaceId())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .publicSlug(dto.getPublicSlug())
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                // Note: statusId, createdBy, publishedAt, etc., are not in the DTO.
                // They will remain null here and should be set in your Service layer.
                .build();
    }

    public static FormDto ptojectionToDto(FormProjection projection) {
        if (projection == null) return null;

        return FormDto.builder()
                .id(projection.getId())
                .workspaceId(projection.getWorkspaceId())
                .title(projection.getTitle())
                .description(projection.getDescription())
                .publicSlug(projection.getPublicSlug())
                .isActive(projection.getIsActive())
                // Magic happens here: Pass the nested fields to the Field Mapper!
                .fields(FormFieldMapper.toDtoList(projection.getFormFields()))
                .build();
    }
}
