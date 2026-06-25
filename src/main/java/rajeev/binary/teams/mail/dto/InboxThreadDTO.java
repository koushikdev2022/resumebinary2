package rajeev.binary.teams.mail.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InboxThreadDTO {
    private Long messageGroupId;
    private Long workspaceId;
    private Long formId;
    private String candidateEmail;
    private String candidateName;
    private String latestMessageContent;
    private LocalDateTime latestMessageTime;
    private String senderType;
}