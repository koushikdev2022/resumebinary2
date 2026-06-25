package rajeev.binary.teams.form.mapper;

import rajeev.binary.teams.form.dto.FormFieldOptionDto;
import rajeev.binary.teams.form.entity.FormFieldOptionEntity;
import rajeev.binary.teams.form.projection.formdataprojection.FormFieldOptionProjection;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FormFieldOptionMapper {

    // --- SINGLE OBJECT MAPPERS ---

    public static FormFieldOptionDto toDto(FormFieldOptionEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormFieldOptionDto.builder()
                .id(entity.getId())
                .optionLabel(entity.getOptionLabel())
                .sortOrder(entity.getSortOrder())
                .build();
    }

    public static FormFieldOptionEntity toEntity(FormFieldOptionDto dto) {
        if (dto == null) {
            return null;
        }

        return FormFieldOptionEntity.builder()
                .id(dto.getId())
                .optionLabel(dto.getOptionLabel())
                .sortOrder(dto.getSortOrder())
                // Since isActive is not in the DTO, we enforce the default DB value here
                // Note: fieldId, statusId, and createdAt will remain null here and
                // should be handled in your service logic when associating with a FormField.
                .isActive(true)
                .build();
    }

    // --- LIST MAPPERS ---

    public static List<FormFieldOptionDto> toDtoList(List<FormFieldOptionEntity> entities) {
        if (entities == null || entities.isEmpty()) {
            return Collections.emptyList();
        }

        return entities.stream()
                .map(FormFieldOptionMapper::toDto)
                .collect(Collectors.toList());
    }

    public static List<FormFieldOptionEntity> toEntityList(List<FormFieldOptionDto> dtos) {
        if (dtos == null || dtos.isEmpty()) {
            return Collections.emptyList();
        }

        return dtos.stream()
                .map(FormFieldOptionMapper::toEntity)
                .collect(Collectors.toList());
    }

    public static FormFieldOptionDto projectionToDto(FormFieldOptionProjection projection) {
        if (projection == null) return null;

        return FormFieldOptionDto.builder()
                .id(projection.getId())
                .optionLabel(projection.getOptionLabel())
                .sortOrder(projection.getSortOrder())
                .build();
    }

    // Maps a Collection/Set of projections into a sorted List of DTOs
    public static List<FormFieldOptionDto> toDtoList(Collection<FormFieldOptionProjection> projections) {
        if (projections == null || projections.isEmpty()) return Collections.emptyList();

        return projections.stream()
                .sorted(Comparator.comparing(FormFieldOptionProjection::getSortOrder, Comparator.nullsLast(Integer::compareTo)))
                .map(FormFieldOptionMapper::projectionToDto)
                .collect(Collectors.toList());
    }
}