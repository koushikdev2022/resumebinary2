package rajeev.binary.teams.admin.plan.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlanAdminAccessDto {
    private Long id;
    private Integer maxCandidates;
    private Integer maxHiringTeamMembers;
    private Integer maxJobApplicationLinks;
    private Integer maxHiringStages;
    private Boolean candidateDashboard;
    private Boolean assignmentToRecruiters;
    private Boolean notesInterviewComments;
    private Integer resumeStorageGb;
    private Boolean candidateVideoIntro;
    private Integer videoStorageGb;
    private Integer videoAvailabilityDays;
    private Integer maxEmails;
    private String emailLimitType;
    private Boolean chromeExtension;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
