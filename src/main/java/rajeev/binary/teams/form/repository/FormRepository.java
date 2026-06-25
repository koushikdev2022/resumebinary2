package rajeev.binary.teams.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.form.entity.FormEntity;


public interface FormRepository extends JpaRepository<FormEntity,Long>, JpaSpecificationExecutor<FormEntity> {
}
