package rajeev.binary.teams.fromsubmit.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestFormSubmissionDto {

    private Long id;

    @NotNull(message="formId is required")
    private Long formId;

    private Long candidateId;

    private Long currentStageId;
    private BigDecimal aiScore;
    private Long statusId;
    private Boolean isActive;
    private LocalDateTime submittedAt;

    @Valid
    List<RequestSubmissionAnsDto> requestSubmissionAnsDto;
}
