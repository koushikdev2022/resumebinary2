package rajeev.binary.teams.plan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.plan.entity.PlanEntity;

import java.util.Optional;

public interface PlanRepository extends JpaRepository<PlanEntity, Long>, JpaSpecificationExecutor<PlanEntity> {

    Optional<PlanEntity> findByCode(String code);
}
