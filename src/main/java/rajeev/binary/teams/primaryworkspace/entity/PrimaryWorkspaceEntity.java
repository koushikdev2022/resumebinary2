package rajeev.binary.teams.primaryworkspace.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.time.LocalDateTime;

@Entity
@Table(name = "primary_organization_workspace_table")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrimaryWorkspaceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(name = "workspace_id", nullable = false)
    private Long workspaceId;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", insertable = false,updatable = false)
    private OrganizationEntity organization;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workspace_id", insertable = false,updatable = false)
    private WorkspaceEntity workspace;


}
