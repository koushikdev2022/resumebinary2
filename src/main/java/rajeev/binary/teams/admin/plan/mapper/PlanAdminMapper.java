package rajeev.binary.teams.admin.plan.mapper;


import rajeev.binary.teams.admin.plan.dto.PlanAdminAccessDto;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;
import rajeev.binary.teams.plan.entity.PlanAccessEntity;
import rajeev.binary.teams.plan.entity.PlanEntity;

import java.util.List;
import java.util.stream.Collectors;

public class PlanAdminMapper {

    /**
     * Converts PlanEntity to PlanAdminDto including nested access rights
     */
    public static PlanAdminDto toDto(PlanEntity entity) {
        if (entity == null) {
            return null;
        }

        return PlanAdminDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .code(entity.getCode())
                .price(entity.getPrice())
                .billingCycle(entity.getBillingCycle())
                .currency(entity.getCurrency())
                .razorpayPlanId(entity.getRazorpayPlanId())
                .description(entity.getDescription())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                // Convert the nested OneToOne mapped entity relationship
                .planAdminAccess(toAccessDto(entity.getPlanAccess()))
                .build();
    }

    /**
     * Helper to convert PlanAccessEntity to PlanAdminAccessDto
     */
    public static PlanAdminAccessDto toAccessDto(PlanAccessEntity entity) {
        if (entity == null) {
            return null;
        }

        return PlanAdminAccessDto.builder()
                .id(entity.getId())
                .maxCandidates(entity.getMaxCandidates())
                .maxHiringTeamMembers(entity.getMaxHiringTeamMembers())
                .maxJobApplicationLinks(entity.getMaxJobApplicationLinks())
                .maxHiringStages(entity.getMaxHiringStages())
                .candidateDashboard(entity.getCandidateDashboard())
                .assignmentToRecruiters(entity.getAssignmentToRecruiters())
                .notesInterviewComments(entity.getNotesInterviewComments())
                .resumeStorageGb(entity.getResumeStorageGb())
                .candidateVideoIntro(entity.getCandidateVideoIntro())
                .videoStorageGb(entity.getVideoStorageGb())
                .videoAvailabilityDays(entity.getVideoAvailabilityDays())
                .maxEmails(entity.getMaxEmails())
                .emailLimitType(entity.getEmailLimitType())
                .chromeExtension(entity.getChromeExtension())
                .isActive(entity.getIsActive())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
