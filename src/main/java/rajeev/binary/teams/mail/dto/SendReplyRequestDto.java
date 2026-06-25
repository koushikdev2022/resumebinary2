package rajeev.binary.teams.mail.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SendReplyRequestDto {

    @NotBlank(message="email is required")
    private String candidateEmail;

    @NotBlank(message="message is required")
    private String messageBody;

    @NotNull(message="workspaceId is required")
    private Long workspaceId;

    @NotNull(message = "formId is required")
    private Long formId;
}