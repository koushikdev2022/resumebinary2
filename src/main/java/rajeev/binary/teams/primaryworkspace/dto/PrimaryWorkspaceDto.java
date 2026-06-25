package rajeev.binary.teams.primaryworkspace.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrimaryWorkspaceDto {

    private Long id;
    private Long organizationId;
    private Long workspaceId;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
