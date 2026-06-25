package rajeev.binary.teams.user.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkspaceUserDto {
    private Long id;
    private Long workspaceId;
    private Long userId;
    private Long roleId;
    private Boolean status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}