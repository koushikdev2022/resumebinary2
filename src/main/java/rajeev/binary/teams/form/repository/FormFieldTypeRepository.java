package rajeev.binary.teams.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;

public interface FormFieldTypeRepository extends JpaRepository<FormFieldTypeEntity,Long>, JpaSpecificationExecutor<FormFieldTypeEntity> {
}
