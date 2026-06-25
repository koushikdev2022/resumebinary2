package rajeev.binary.teams.organization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.organization.entity.OrganizationEntity;

import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<OrganizationEntity,Long>,
        JpaSpecificationExecutor<OrganizationEntity> {

    Optional<OrganizationEntity> findByEmail(String email);
}
