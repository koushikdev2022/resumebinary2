package rajeev.binary.teams.admin.plan.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.admin.plan.dto.PlanAdminAccessDto;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;
import rajeev.binary.teams.admin.plan.mapper.PlanAdminMapper;
import rajeev.binary.teams.admin.plan.specification.PlanAdminSpecification;
import rajeev.binary.teams.plan.entity.PlanAccessEntity;
import rajeev.binary.teams.plan.entity.PlanEntity;
import rajeev.binary.teams.plan.repository.PlanAccessRepository;
import rajeev.binary.teams.plan.repository.PlanRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlanAdminService {
    private final PlanRepository planRepository;
    private final PlanAccessRepository planAccessRepository;
    public List<PlanAdminDto> plan(){
        Specification<PlanEntity> spec = PlanAdminSpecification.price();
        List<PlanEntity> plan  = planRepository.findAll(spec);
        return plan.stream()
                .map(PlanAdminMapper::toDto)
                .collect(Collectors.toList());
    }
    @Transactional
    public PlanAdminDto updatePlan(Long id, PlanAdminDto dto) {
        PlanEntity planEntity = planRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan record not found with id: " + id));

        // Sync values from Incoming DTO down to existing DB Entity
        planEntity.setName(dto.getName());
        planEntity.setCode(dto.getCode());
        planEntity.setPrice(dto.getPrice());
        planEntity.setBillingCycle(dto.getBillingCycle());
        planEntity.setCurrency(dto.getCurrency());
        planEntity.setRazorpayPlanId(dto.getRazorpayPlanId());
        planEntity.setDescription(dto.getDescription());
        planEntity.setIsActive(dto.getIsActive());

        PlanEntity updatedEntity = planRepository.save(planEntity);
        return PlanAdminMapper.toDto(updatedEntity);
    }

    // Service logic to update child access limits
    @Transactional
    public PlanAdminAccessDto updatePlanAccess(Long id, PlanAdminAccessDto dto) {
        // Look up by explicit entry access ID
        PlanAccessEntity accessEntity = planAccessRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plan access profile not found for id: " + id));

        accessEntity.setMaxCandidates(dto.getMaxCandidates());
        accessEntity.setMaxHiringTeamMembers(dto.getMaxHiringTeamMembers());
        accessEntity.setMaxJobApplicationLinks(dto.getMaxJobApplicationLinks());
        accessEntity.setMaxHiringStages(dto.getMaxHiringStages());
        accessEntity.setCandidateDashboard(dto.getCandidateDashboard());
        accessEntity.setAssignmentToRecruiters(dto.getAssignmentToRecruiters());
        accessEntity.setNotesInterviewComments(dto.getNotesInterviewComments());
        accessEntity.setResumeStorageGb(dto.getResumeStorageGb());
        accessEntity.setCandidateVideoIntro(dto.getCandidateVideoIntro());
        accessEntity.setVideoStorageGb(dto.getVideoStorageGb());
        accessEntity.setVideoAvailabilityDays(dto.getVideoAvailabilityDays());
        accessEntity.setMaxEmails(dto.getMaxEmails());
        accessEntity.setEmailLimitType(dto.getEmailLimitType());
        accessEntity.setChromeExtension(dto.getChromeExtension());
        accessEntity.setIsActive(dto.getIsActive());

        PlanAccessEntity updatedAccess = planAccessRepository.save(accessEntity);

        // This maps the updated access entity back to its respective DTO
        return PlanAdminMapper.toAccessDto(updatedAccess);
    }
}
