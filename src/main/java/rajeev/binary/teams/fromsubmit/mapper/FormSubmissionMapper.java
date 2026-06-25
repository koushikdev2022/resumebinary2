package rajeev.binary.teams.fromsubmit.mapper;


import rajeev.binary.teams.form.mapper.FormMapper;
import rajeev.binary.teams.fromsubmit.dto.FormSubmissionDto;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;

import java.util.Collections;

public class FormSubmissionMapper {

    // Hide the public constructor since this is a static utility class
    private FormSubmissionMapper() {}

    public static FormSubmissionDto toDto(FormSubmissionEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormSubmissionDto.builder()
                .id(entity.getId())
                .formId(entity.getFormId())
                .candidateId(entity.getCandidateId())
                .currentStageId(entity.getCurrentStageId())
                .aiScore(entity.getAiScore())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .submittedAt(entity.getSubmittedAt())
                .build();
    }
    public static FormSubmissionDto toDtoCandidate(FormSubmissionEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormSubmissionDto.builder()
                .id(entity.getId())
                .formId(entity.getFormId())
                .candidateId(entity.getCandidateId())
                .currentStageId(entity.getCurrentStageId())
                .aiScore(entity.getAiScore())
                .candidate(entity.getCandidate()!= null ? CandidateMapper.toDto(entity.getCandidate()):null)
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .submittedAt(entity.getSubmittedAt())
                .build();
    }

    public static FormSubmissionEntity toEntity(FormSubmissionDto dto) {
        if (dto == null) {
            return null;
        }

        return FormSubmissionEntity.builder()
                .id(dto.getId())
                .formId(dto.getFormId())
                .candidateId(dto.getCandidateId())
                .currentStageId(dto.getCurrentStageId())
                .aiScore(dto.getAiScore())
                .statusId(dto.getStatusId())
                // Ensure default true if null is passed from frontend
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .submittedAt(dto.getSubmittedAt())
                .build();
    }

    public static FormSubmissionDto toDtoList(FormSubmissionEntity entity) {
        if (entity == null) {
            return null;
        }

        return FormSubmissionDto.builder()
                .id(entity.getId())
                .formId(entity.getFormId())
                .candidateId(entity.getCandidateId())
                .currentStageId(entity.getCurrentStageId())
                .aiScore(entity.getAiScore())
                .statusId(entity.getStatusId())
                .form(entity.getForm()!= null ? FormMapper.toDtoCandidate(entity.getForm()) : null)
                .formSubmissionAnswerDto(entity.getFormSubmissionAnswer()!=null ? entity.getFormSubmissionAnswer().stream().map(FormSubmissionAnswerMapper::toDto).toList(): Collections.emptyList())
                .isActive(entity.getIsActive())
                .submittedAt(entity.getSubmittedAt())
                .build();
    }

}
