package rajeev.binary.teams.admin.organization.dto;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FormSubmissionAdminDto {
    private Long id;
    private Long formId;
    private LocalDateTime submittedAt;
}
