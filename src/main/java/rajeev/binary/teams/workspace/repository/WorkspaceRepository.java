package rajeev.binary.teams.workspace.repository;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;

import java.util.Optional;

public interface WorkspaceRepository extends JpaRepository<WorkspaceEntity,Long>, JpaSpecificationExecutor<WorkspaceEntity> {

    Optional<WorkspaceEntity> findByNameAndOrganizationId(String name, Long id);
    Optional<WorkspaceEntity> findByIdAndOrganizationId(Long id,Long oid);

}
