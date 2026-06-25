package rajeev.binary.teams.form.mapper;



import rajeev.binary.teams.form.dto.FormFieldDto;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.form.projection.formdataprojection.FormFieldProjection;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FormFieldMapper {

    // --- SINGLE OBJECT MAPPERS ---

    public static FormFieldDto toDto(FormFieldEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormFieldDto.builder()
                .id(entity.getId())
                .fieldTypeId(entity.getFieldTypeId())
                .label(entity.getLabel())
                .placeholder(entity.getPlaceholder())
                .image(entity.getImage())
                .isRequired(entity.getIsRequired())
                .sortOrder(entity.getSortOrder())
                .options(Collections.emptyList())
                .build();
    }
    public static FormFieldDto toDtoCandidate(FormFieldEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormFieldDto.builder()
                .id(entity.getId())
                .fieldTypeId(entity.getFieldTypeId())
                .label(entity.getLabel())
                .placeholder(entity.getPlaceholder())
                .image(entity.getImage())
                .isRequired(entity.getIsRequired())
                .sortOrder(entity.getSortOrder())
                .options(entity.getFormFieldOptions() != null ? entity.getFormFieldOptions().stream().map(FormFieldOptionMapper::toDto).toList() : Collections.emptyList())
                .formFieldType(entity.getFormFieldTypeEntity() != null ? FormFieldTypeMapper.toDto(entity.getFormFieldTypeEntity()) : null)
                .build();
    }

    public static FormFieldDto toDtoCandidateList(FormFieldEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormFieldDto.builder()
                .id(entity.getId())
                .fieldTypeId(entity.getFieldTypeId())
                .label(entity.getLabel())
                .placeholder(entity.getPlaceholder())
                .image(entity.getImage())
                .isRequired(entity.getIsRequired())
                .sortOrder(entity.getSortOrder())
                .options(entity.getFormFieldOptions() != null ? entity.getFormFieldOptions().stream().map(FormFieldOptionMapper::toDto).toList() : Collections.emptyList())
                .formFieldType(entity.getFormFieldTypeEntity() != null ? FormFieldTypeMapper.toDto(entity.getFormFieldTypeEntity()) : null)
                .build();
    }

    public static FormFieldEntity toEntity(FormFieldDto dto) {
        if (dto == null) {
            return null;
        }

        return FormFieldEntity.builder()
                .id(dto.getId())
                .fieldTypeId(dto.getFieldTypeId())
                .label(dto.getLabel())
                .placeholder(dto.getPlaceholder())
                .image(dto.getImage())
                .isRequired(dto.getIsRequired() != null ? dto.getIsRequired() : false)
                .sortOrder(dto.getSortOrder())
                .isSearchable(false)
                .isActive(true)
                .build();
    }

    // --- LIST MAPPERS ---

    public static List<FormFieldDto> toDtoList(List<FormFieldEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }

        return entities.stream()
                .map(FormFieldMapper::toDto)
                .collect(Collectors.toList());
    }

    public static List<FormFieldEntity> toEntityList(List<FormFieldDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }

        return dtos.stream()
                .map(FormFieldMapper::toEntity)
                .collect(Collectors.toList());
    }


    public static FormFieldDto projectionToDto(FormFieldProjection projection) {
        if (projection == null) return null;

        return FormFieldDto.builder()
                .id(projection.getId())
                .fieldTypeId(projection.getFieldTypeId())
                .label(projection.getLabel())
                .placeholder(projection.getPlaceholder())
                .image(projection.getImage())
                .isRequired(projection.getIsRequired())
                .sortOrder(projection.getSortOrder())
                .formFieldType(FormFieldTypeMapper.projectionToDto(projection.getFormFieldTypeEntity()))
                .options(FormFieldOptionMapper.toDtoList(projection.getFormFieldOptions()))
                .build();
    }

    // Maps a Collection/Set of projections into a sorted List of DTOs
    public static List<FormFieldDto> toDtoList(Collection<FormFieldProjection> projections) {
        if (projections == null || projections.isEmpty()) return Collections.emptyList();

        return projections.stream()
                .sorted(Comparator.comparing(FormFieldProjection::getSortOrder, Comparator.nullsLast(Integer::compareTo)))
                .map(FormFieldMapper::projectionToDto)
                .collect(Collectors.toList());
    }
}
