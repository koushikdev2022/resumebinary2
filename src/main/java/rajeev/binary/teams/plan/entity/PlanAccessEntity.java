package rajeev.binary.teams.plan.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "plan_access")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanAccessEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plan_id", referencedColumnName = "id")
    private PlanEntity plan;

    @Column(name = "max_candidates")
    private Integer maxCandidates;

    @Column(name = "max_hiring_team_members")
    private Integer maxHiringTeamMembers;

    @Column(name = "max_job_application_links")
    private Integer maxJobApplicationLinks;

    @Column(name = "max_hiring_stages")
    private Integer maxHiringStages;

    @Column(name = "candidate_dashboard")
    private Boolean candidateDashboard;

    @Column(name = "assignment_to_recruiters")
    private Boolean assignmentToRecruiters;

    @Column(name = "notes_interview_comments")
    private Boolean notesInterviewComments;

    @Column(name = "resume_storage_gb")
    private Integer resumeStorageGb;

    @Column(name = "candidate_video_intro")
    private Boolean candidateVideoIntro;

    @Column(name = "video_storage_gb")
    private Integer videoStorageGb;

    @Column(name = "video_availability_days")
    private Integer videoAvailabilityDays;

    @Column(name = "max_emails")
    private Integer maxEmails;

    @Column(name = "email_limit_type")
    private String emailLimitType;

    @Column(name = "chrome_extension")
    private Boolean chromeExtension;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}
