package rajeev.binary.teams.mail.mapper;

import rajeev.binary.teams.mail.dto.MessageGroupDto;
import rajeev.binary.teams.mail.entity.MassageGroupEntity;

public class MessageGroupMapper {

    public static MessageGroupDto toDto(MassageGroupEntity entity) {
        if (entity == null) {
            return null;
        }

        return MessageGroupDto.builder()
                .id(entity.getId())
                .workspaceId(entity.getWorkspaceId())
                .formId(entity.getFormId())
                .candidateEmail(entity.getCandidateEmail())
                .uniqueCode(entity.getUniqueCode())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .build();
    }


    public static MassageGroupEntity toEntity(MessageGroupDto dto) {
        if (dto == null) {
            return null;
        }

        return MassageGroupEntity.builder()
                .id(dto.getId())
                .workspaceId(dto.getWorkspaceId())
                .formId(dto.getFormId())
                .candidateEmail(dto.getCandidateEmail())
                .uniqueCode(dto.getUniqueCode())
                .status(dto.getStatus() != null ? dto.getStatus() : "OPEN")
                .build();
    }
}
