package rajeev.binary.teams.form.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "forms")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "workspace_id")
    private Long workspaceId;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(name = "public_slug", unique = true)
    private String publicSlug;

    @Column(name = "status_id")
    private Long statusId;

    @Column(name="image")
    private String image;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "form", cascade = CascadeType.ALL, orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("sortOrder ASC")
    private Set<FormFieldEntity> formFields;

    @OneToMany(mappedBy = "form",cascade = CascadeType.ALL,orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("id DESC")
    private Set<FormSubmissionEntity> formSubmissions;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="workspace_id",insertable=false,updatable = false)
    private WorkspaceEntity workspace;

}
