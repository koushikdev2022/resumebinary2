package rajeev.binary.teams.mail.mapper;

import rajeev.binary.teams.mail.dto.MessageDto;
import rajeev.binary.teams.mail.entity.MessageEntity;

public class MessageMapper {

    public static MessageDto toDto(MessageEntity entity) {
        if (entity == null) return null;

        return MessageDto.builder()
                .id(entity.getId())
                .messageGroupId(entity.getMessageGroupId())
                .content(entity.getContent())
                .senderType(entity.getSenderType())
                .sentAt(entity.getSentAt())
                .build();
    }

    public static MessageEntity toEntity(MessageDto dto) {
        if (dto == null) return null;

        return MessageEntity.builder()
                .id(dto.getId())
                .messageGroupId(dto.getMessageGroupId())
                .content(dto.getContent())
                .senderType(dto.getSenderType())
                .build();
    }
}