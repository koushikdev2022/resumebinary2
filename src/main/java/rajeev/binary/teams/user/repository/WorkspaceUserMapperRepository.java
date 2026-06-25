package rajeev.binary.teams.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.user.entity.WorkspaceUserEntity;

import java.util.Optional;

public interface WorkspaceUserMapperRepository extends JpaRepository<WorkspaceUserEntity,Long>, JpaSpecificationExecutor<WorkspaceUserEntity> {
    Optional<WorkspaceUserEntity> findByWorkspaceIdAndUserId(Long workspaceId, Long userId);
}
