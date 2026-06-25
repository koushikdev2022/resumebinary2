package rajeev.binary.teams.fromsubmit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;

@Repository
public interface FormSubmissionRepository extends JpaRepository<FormSubmissionEntity, Long>, JpaSpecificationExecutor<FormSubmissionEntity> {
}
