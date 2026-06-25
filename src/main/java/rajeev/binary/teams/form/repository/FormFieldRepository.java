package rajeev.binary.teams.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.form.entity.FormFieldEntity;

public interface FormFieldRepository extends JpaRepository<FormFieldEntity,Long>, JpaSpecificationExecutor<FormFieldEntity> {
}
