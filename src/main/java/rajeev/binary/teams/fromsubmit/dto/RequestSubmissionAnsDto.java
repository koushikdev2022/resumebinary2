package rajeev.binary.teams.fromsubmit.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestSubmissionAnsDto {
    private Long id;

    private Long submissionId;

    @NotNull(message = "fieldId is required")
    private Long fieldId;

    @NotNull(message = "ans is required")
    private String ans;

    private LocalDateTime createdAt;
}
