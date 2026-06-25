package rajeev.binary.teams.plan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.plan.dto.PlanDto;
import rajeev.binary.teams.plan.dto.projection.PlanProjectionDto;
import rajeev.binary.teams.plan.entity.PlanEntity;
import rajeev.binary.teams.plan.mapper.PlanMapper;
import rajeev.binary.teams.plan.repository.PlanRepository;
import rajeev.binary.teams.plan.repository.specification.PlanSpecifications;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository planRepository;

    public List<PlanDto> getAllPlans() {
        Specification<PlanEntity> spec = PlanSpecifications.isActive();
        List<PlanProjectionDto> projections = planRepository.findBy(spec,
                query -> query.as(PlanProjectionDto.class).all()
        );
        return PlanMapper.projectionToDtoList(projections);
    }
}
