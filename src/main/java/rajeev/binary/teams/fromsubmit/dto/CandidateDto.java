package rajeev.binary.teams.fromsubmit.dto;

import lombok.*;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateDto {
    private Long id;
    private String fullName;
    private String email;
    private Long statusId;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    List<FormSubmissionDto> formSubmissionDto;

}