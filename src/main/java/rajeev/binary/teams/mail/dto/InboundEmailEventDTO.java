package rajeev.binary.teams.mail.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InboundEmailEventDTO {
    private String fromEmail;
    private String toUniqueCode;
    private String rawContent;
}