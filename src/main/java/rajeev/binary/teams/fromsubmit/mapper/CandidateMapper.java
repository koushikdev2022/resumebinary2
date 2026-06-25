package rajeev.binary.teams.fromsubmit.mapper;


import rajeev.binary.teams.fromsubmit.dto.CandidateDto;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;

import java.util.Collections;

public class CandidateMapper {

    // Hide the public constructor since this is a static utility class
    private CandidateMapper() {}

    public static CandidateDto toDto(CandidateEntity entity) {
        if (entity == null) {
            return null;
        }

        return CandidateDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public static CandidateDto toDtoList(CandidateEntity entity) {
        if (entity == null) {
            return null;
        }

        return CandidateDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .statusId(entity.getStatusId())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .formSubmissionDto(entity.getSubmissions() != null?entity.getSubmissions().stream().map(data-> FormSubmissionMapper.toDtoList(data)).toList(): Collections.emptyList())
                .build();
    }

    public static CandidateEntity toEntity(CandidateDto dto) {
        if (dto == null) {
            return null;
        }

        return CandidateEntity.builder()
                .id(dto.getId())
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .statusId(dto.getStatusId())
                // Keep the default to true if the DTO comes in with a null active status
                .isActive(dto.getIsActive() != null ? dto.getIsActive() : true)
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }
}