package rajeev.binary.teams.userrole.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.userrole.entity.MasterUserRoleEntity;


@Repository
public interface UserRoleRepository extends JpaRepository<MasterUserRoleEntity, Long> {
}
