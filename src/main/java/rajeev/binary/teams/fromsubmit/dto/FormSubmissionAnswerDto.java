package rajeev.binary.teams.fromsubmit.dto;


import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormSubmissionAnswerDto {
    private Long id;

    private Long submissionId;

    private Long fieldId;

    private String textValue;
    private BigDecimal numberValue;
    private LocalDate dateValue;
    private String imageUrl;
    private String videoUrl;
    private LocalDateTime createdAt;
}