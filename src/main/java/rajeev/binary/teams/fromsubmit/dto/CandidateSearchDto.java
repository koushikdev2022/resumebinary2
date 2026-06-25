package rajeev.binary.teams.fromsubmit.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateSearchDto {
    private String email;
    private Long workspaceId;
    private Long candidateId;
    private Long formId;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    @Builder.Default
    private Integer page = 0;

    @Builder.Default
    private Integer size = 10;

}
