package rajeev.binary.teams.fromsubmit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionAnswerEntity;

@Repository
public interface FormSubmissionAnswerRepository extends JpaRepository<FormSubmissionAnswerEntity, Long>,JpaSpecificationExecutor<FormSubmissionAnswerEntity>{

}
