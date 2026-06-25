package rajeev.binary.teams.fromsubmit.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RequestCandidateDto {
    private Long id;

    @NotNull(message = "fullName cannot be null")
    private String fullName;

    @NotNull(message = "email cannot be null")
    private String email;
    private Long statusId;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Valid
    private RequestFormSubmissionDto requestFormSubmissionDto;
}
