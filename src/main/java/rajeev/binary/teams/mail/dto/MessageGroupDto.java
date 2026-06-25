package rajeev.binary.teams.mail.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageGroupDto {
    private Long id;
    private Long workspaceId;
    private Long formId;
    private String candidateEmail;
    private String uniqueCode;
    private String status;
    private LocalDateTime createdAt;
}