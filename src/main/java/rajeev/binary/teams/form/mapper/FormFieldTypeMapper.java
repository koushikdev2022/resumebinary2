package rajeev.binary.teams.form.mapper;

import rajeev.binary.teams.form.dto.FormFieldTypeDto;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;
import rajeev.binary.teams.form.projection.formdataprojection.FormFieldTypeProjection;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class FormFieldTypeMapper {

    // --- SINGLE OBJECT MAPPERS ---

    public static FormFieldTypeDto toDto(FormFieldTypeEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormFieldTypeDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .isActive(entity.getIsActive())
                .build();
    }

    public static FormFieldTypeEntity toEntity(FormFieldTypeDto dto) {
        if (dto == null) {
            return null;
        }

        return FormFieldTypeEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .code(dto.getCode())
                // Ensure isActive defaults to true if not provided in the DTO,
                // as Lombok @Builder ignores field initializers without @Builder.Default
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .build();
    }

    // --- LIST MAPPERS ---

    public static List<FormFieldTypeDto> toDtoList(List<FormFieldTypeEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }

        return entities.stream()
                .map(FormFieldTypeMapper::toDto)
                .collect(Collectors.toList());
    }

    public static List<FormFieldTypeEntity> toEntityList(List<FormFieldTypeDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }

        return dtos.stream()
                .map(FormFieldTypeMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static FormFieldTypeDto projectionToDto(FormFieldTypeProjection projection) {
        if (projection == null) {
            return null;
        }

        return FormFieldTypeDto.builder()
                .id(projection.getId())
                .name(projection.getName())
                .code(projection.getCode())
                .isActive(projection.getIsActive())
                .build();
    }
}
