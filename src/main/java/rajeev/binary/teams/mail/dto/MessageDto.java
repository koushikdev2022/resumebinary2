package rajeev.binary.teams.mail.dto;


import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageDto {
    private Long id;
    private Long messageGroupId;
    private String content;
    private String senderType;
    private LocalDateTime sentAt;
}
