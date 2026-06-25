package rajeev.binary.teams.plan.dto.projection;

import java.time.LocalDateTime;

public interface PlanAccessProjectionDto {
    Long getId();
    Integer getMaxCandidates();
    Integer getMaxHiringTeamMembers();
    Integer getMaxJobApplicationLinks();
    Integer getMaxHiringStages();
    Boolean getCandidateDashboard();
    Boolean getAssignmentToRecruiters();
    Boolean getNotesInterviewComments();
    Integer getResumeStorageGb();
    Boolean getCandidateVideoIntro();
    Integer getVideoStorageGb();
    Integer getVideoAvailabilityDays();
    Integer getMaxEmails();
    String getEmailLimitType();
    Boolean getChromeExtension();
    Boolean getIsActive();
    LocalDateTime getCreatedAt();
    LocalDateTime getUpdatedAt();
}
