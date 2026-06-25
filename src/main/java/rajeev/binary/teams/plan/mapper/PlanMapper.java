package rajeev.binary.teams.plan.mapper;

import rajeev.binary.teams.plan.dto.PlanAccessDto;
import rajeev.binary.teams.plan.dto.PlanDto;
import rajeev.binary.teams.plan.dto.projection.PlanAccessProjectionDto;
import rajeev.binary.teams.plan.dto.projection.PlanProjectionDto;
import rajeev.binary.teams.plan.entity.PlanAccessEntity;
import rajeev.binary.teams.plan.entity.PlanEntity;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PlanMapper {

    private PlanMapper() {}

    public static PlanDto toDto(PlanEntity entity) {
        if (entity == null) return null;

        return PlanDto.builder()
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
                .planAccess(toAccessDto(entity.getPlanAccess()))
                .build();
    }

    public static PlanAccessDto toAccessDto(PlanAccessEntity entity) {
        if (entity == null) return null;

        return PlanAccessDto.builder()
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

    public static PlanAccessDto fromAccessProjection(PlanAccessProjectionDto projection) {
        if (projection == null) return null;

        return PlanAccessDto.builder()
                .id(projection.getId())
                .maxCandidates(projection.getMaxCandidates())
                .maxHiringTeamMembers(projection.getMaxHiringTeamMembers())
                .maxJobApplicationLinks(projection.getMaxJobApplicationLinks())
                .maxHiringStages(projection.getMaxHiringStages())
                .candidateDashboard(projection.getCandidateDashboard())
                .assignmentToRecruiters(projection.getAssignmentToRecruiters())
                .notesInterviewComments(projection.getNotesInterviewComments())
                .resumeStorageGb(projection.getResumeStorageGb())
                .candidateVideoIntro(projection.getCandidateVideoIntro())
                .videoStorageGb(projection.getVideoStorageGb())
                .videoAvailabilityDays(projection.getVideoAvailabilityDays())
                .maxEmails(projection.getMaxEmails())
                .emailLimitType(projection.getEmailLimitType())
                .chromeExtension(projection.getChromeExtension())
                .isActive(projection.getIsActive())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .build();
    }

    public static PlanDto fromProjection(PlanProjectionDto projection) {
        if (projection == null) return null;

        return PlanDto.builder()
                .id(projection.getId())
                .name(projection.getName())
                .code(projection.getCode())
                .price(projection.getPrice())
                .billingCycle(projection.getBillingCycle())
                .currency(projection.getCurrency())
                .razorpayPlanId(projection.getRazorpayPlanId())
                .description(projection.getDescription())
                .isActive(projection.getIsActive())
                .createdAt(projection.getCreatedAt())
                .updatedAt(projection.getUpdatedAt())
                .planAccess(fromAccessProjection(projection.getPlanAccess()))
                .build();
    }

    public static List<PlanDto> toDtoList(List<PlanEntity> entities) {
        if (entities == null || entities.isEmpty()) return Collections.emptyList();
        return entities.stream().map(PlanMapper::toDto).collect(Collectors.toList());
    }

    public static List<PlanDto> projectionToDtoList(List<PlanProjectionDto> projections) {
        if (projections == null || projections.isEmpty()) return Collections.emptyList();
        return projections.stream().map(PlanMapper::fromProjection).collect(Collectors.toList());
    }
}
