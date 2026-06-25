package rajeev.binary.teams.fromsubmit.mapper;


import rajeev.binary.teams.fromsubmit.dto.FormSubmissionAnswerDto;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionAnswerEntity;

public class FormSubmissionAnswerMapper {

    // Hide the public constructor since this is a static utility class
    private FormSubmissionAnswerMapper() {}

    public static FormSubmissionAnswerDto toDto(FormSubmissionAnswerEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormSubmissionAnswerDto.builder()
                .id(entity.getId())
                .submissionId(entity.getSubmissionId())
                .fieldId(entity.getFieldId())
                .textValue(entity.getTextValue())
                .numberValue(entity.getNumberValue())
                .dateValue(entity.getDateValue())
                .imageUrl(entity.getImageUrl())
                .videoUrl(entity.getVideoUrl())
                .createdAt(entity.getCreatedAt())
                .build();
    }

    public static FormSubmissionAnswerEntity toEntity(FormSubmissionAnswerDto dto) {
        if (dto == null) {
            return null;
        }

        return FormSubmissionAnswerEntity.builder()
                .id(dto.getId())
                .submissionId(dto.getSubmissionId())
                .fieldId(dto.getFieldId())
                .textValue(dto.getTextValue())
                .numberValue(dto.getNumberValue())
                .dateValue(dto.getDateValue())
                .imageUrl(dto.getImageUrl())
                .videoUrl(dto.getVideoUrl())
                .createdAt(dto.getCreatedAt())
                .build();
    }
}
