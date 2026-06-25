package rajeev.binary.teams.primaryworkspace.repositroy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;

import java.util.Optional;

public interface PrimaryWorkspaceRepository extends JpaRepository<PrimaryWorkspaceEntity, Long> , JpaSpecificationExecutor<Long> {

    Optional<PrimaryWorkspaceEntity> findByOrganizationId(Long id);
}
