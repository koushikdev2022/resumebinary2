package rajeev.binary.teams.fromsubmit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;

import java.util.Optional;

@Repository
public interface CandidateRepository extends JpaRepository<CandidateEntity, Long>, JpaSpecificationExecutor<CandidateEntity> {

    Optional<CandidateEntity> findByEmail(String email);
    Optional<CandidateEntity> findFirstByEmailIgnoreCase(String email);
}
