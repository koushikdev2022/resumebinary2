package rajeev.binary.teams.fromsubmit.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import rajeev.binary.teams.form.entity.FormEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "form_submissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormSubmissionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "form_id")
    private Long formId;

    @Column(name = "candidate_id")
    private Long candidateId;

    @Column(name = "current_stage_id")
    private Long currentStageId;

    @Column(name = "ai_score")
    private BigDecimal aiScore;

    @Column(name = "status_id")
    private Long statusId;

    @Column(name = "is_active")
    @Builder.Default
    private Boolean isActive = true;

    @Column(name = "submitted_at", insertable = false, updatable = false)
    private LocalDateTime submittedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id" ,insertable = false,updatable = false)
    private CandidateEntity candidate;

    @OneToMany(mappedBy = "formSubmission",cascade = CascadeType.ALL ,orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    @OrderBy("id ASC")
    private Set<FormSubmissionAnswerEntity> formSubmissionAnswer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="form_id",insertable = false,updatable = false)
    private FormEntity form;

}
