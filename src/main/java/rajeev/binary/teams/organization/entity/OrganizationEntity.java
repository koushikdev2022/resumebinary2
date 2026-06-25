package rajeev.binary.teams.organization.entity;



import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.engine.internal.Cascade;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "organizations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String email;

    @Column(name = "logo_url")
    private String logoUrl;

    @Column(nullable = false)
    private String password;

    private String mobile;

    private String avatar;

    private Integer otp;

    @Column(name = "otp_expire")
    private LocalDateTime otpExpire;

    @Column(name = "o_auth")
    private String oAuth;

    @Column(name = "oauth_provider")
    private String oauthProvider;

    @Column(name = "status_id")
    private Long statusId; // Mapping as ID for now. Convert to @ManyToOne if you have a Status entity.

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "organization", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private PrimaryWorkspaceEntity primaryWorkspace;

    @OneToMany(mappedBy = "organizationEntity",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<WorkspaceEntity> workspace;
}
