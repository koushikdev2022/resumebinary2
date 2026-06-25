package rajeev.binary.teams.workspace.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.UpdateTimestamp;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;

import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "workspaces")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WorkspaceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organization_id", nullable = false)
    private Long organizationId;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "public_url")
    private String publicUrl;

    @Column(name = "status_id")
    private Long statusId;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "created_by")
    private Long createdBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "workspace",cascade = CascadeType.ALL,orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("id ASC")
    private Set<FormEntity> forms;

    @OneToOne(mappedBy = "workspace",cascade = CascadeType.ALL,orphanRemoval = true,fetch = FetchType.LAZY)
    private PrimaryWorkspaceEntity primaryWorkspaceEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="organization_id",insertable = false,updatable = false)
    private OrganizationEntity organizationEntity;

}
