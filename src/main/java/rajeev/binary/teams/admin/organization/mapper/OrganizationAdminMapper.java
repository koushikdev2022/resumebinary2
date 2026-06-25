package rajeev.binary.teams.admin.organization.mapper;



import rajeev.binary.teams.admin.organization.dto.*;
import rajeev.binary.teams.form.dto.*;
import rajeev.binary.teams.form.entity.*;
import rajeev.binary.teams.organization.entity.OrganizationEntity;

import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class OrganizationAdminMapper {

    public static List<OrganizationAdminDto> toDtoList(List<OrganizationEntity> entities) {
        if (entities == null) return Collections.emptyList();
        return entities.stream().map(OrganizationAdminMapper::toOrganizationDto).collect(Collectors.toList());
    }

    public static OrganizationAdminDto toOrganizationDto(OrganizationEntity entity) {
        if (entity == null) return null;

        return OrganizationAdminDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .logoUrl(entity.getLogoUrl())
                .mobile(entity.getMobile())
                .avatar(entity.getAvatar())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                // Map the child workspaces (Note: Your field inside OrganizationEntity is called 'workspace')
                .workspaces(toWorkspaceDtoSet(entity.getWorkspace()))
                .build();
    }

    private static Set<WorkspaceAdminDto> toWorkspaceDtoSet(List<WorkspaceEntity> entities) {
        if (entities == null) return Collections.emptySet();
        return entities.stream().map(entity -> WorkspaceAdminDto.builder()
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
                .forms(toFormDtoSet(entity.getForms()))
                .build()
        ).collect(Collectors.toSet());
    }

    private static Set<FormAdminDto> toFormDtoSet(Set<FormEntity> entities) {
        if (entities == null) return Collections.emptySet();
        return entities.stream().map(entity -> FormAdminDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .publicSlug(entity.getPublicSlug())
                .statusId(entity.getStatusId())
                .image(entity.getImage())
                .isActive(entity.getIsActive())
                .createdBy(entity.getCreatedBy())
                .publishedAt(entity.getPublishedAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .formFields(toFormFieldDtoSet(entity.getFormFields()))
                .build()
        ).collect(Collectors.toSet());
    }

    private static Set<FormFieldAdminDto> toFormFieldDtoSet(Set<FormFieldEntity> entities) {
        if (entities == null) return Collections.emptySet();
        return entities.stream().map(entity -> FormFieldAdminDto.builder()
                .id(entity.getId())
                .formId(entity.getFormId())
                .fieldTypeId(entity.getFieldTypeId())
                .label(entity.getLabel())
                .placeholder(entity.getPlaceholder())
                .helpText(entity.getHelpText())
                .isRequired(entity.getIsRequired())
                .isSearchable(entity.getIsSearchable())
                .sortOrder(entity.getSortOrder())
                .image(entity.getImage())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                // Include Field Type details if loaded
                .fieldType(entity.getFormFieldTypeEntity() != null ? entity.getFormFieldTypeEntity().getName() : null)
                .formFieldOptions(toFieldOptionDtoSet(entity.getFormFieldOptions()))
                .build()
        ).collect(Collectors.toSet());
    }

    private static Set<FormFieldOptionAdminDto> toFieldOptionDtoSet(Set<FormFieldOptionEntity> entities) {
        if (entities == null) return Collections.emptySet();
        return entities.stream().map(entity -> FormFieldOptionAdminDto.builder()
                .id(entity.getId())
                .fieldId(entity.getFieldId())
                .optionLabel(entity.getOptionLabel())
                .sortOrder(entity.getSortOrder())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .build()
        ).collect(Collectors.toSet());
    }
}
