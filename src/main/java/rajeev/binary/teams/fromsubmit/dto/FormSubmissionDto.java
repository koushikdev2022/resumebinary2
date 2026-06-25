package rajeev.binary.teams.fromsubmit.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import rajeev.binary.teams.form.dto.FormDto;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormSubmissionDto {
    private Long id;

    @NotNull(message="formId is required")
    private Long formId;

    private Long candidateId;

    private Long currentStageId;
    private BigDecimal aiScore;
    private Long statusId;
    private Boolean isActive;
    private LocalDateTime submittedAt;

    List<FormSubmissionAnswerDto> formSubmissionAnswerDto;
    private FormDto form;

    private CandidateDto candidate;
}
