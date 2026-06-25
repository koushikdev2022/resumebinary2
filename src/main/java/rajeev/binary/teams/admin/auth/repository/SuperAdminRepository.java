package rajeev.binary.teams.admin.auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.admin.auth.entity.SuperAdminEntity;

import java.util.Optional;

@Repository
public interface SuperAdminRepository extends JpaRepository<SuperAdminEntity,Long>, JpaSpecificationExecutor<Long> {
        Optional<SuperAdminEntity> findByEmail(String email);
}
