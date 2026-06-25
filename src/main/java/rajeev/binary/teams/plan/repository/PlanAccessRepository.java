package rajeev.binary.teams.plan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rajeev.binary.teams.plan.entity.PlanAccessEntity;

public interface PlanAccessRepository extends JpaRepository<PlanAccessEntity,Long> {
}
