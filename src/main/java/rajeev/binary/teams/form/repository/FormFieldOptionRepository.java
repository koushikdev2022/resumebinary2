package rajeev.binary.teams.form.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.form.entity.FormFieldOptionEntity;

public interface FormFieldOptionRepository extends JpaRepository<FormFieldOptionEntity, Long> ,JpaSpecificationExecutor<FormFieldOptionEntity> {
}
