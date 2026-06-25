package rajeev.binary.teams.form.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.form.dto.FormFieldTypeDto;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;
import rajeev.binary.teams.form.mapper.FormFieldTypeMapper;
import rajeev.binary.teams.form.repository.FormFieldTypeRepository;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class FormFieldTypeService {

    private final FormFieldTypeRepository formFieldTypeRepository;

    /**
     * Retrieves all form field types.
     *
     * @return List of FormFieldTypeDto
     */
    @Transactional(readOnly = true)
    public List<FormFieldTypeDto> getAllFormFieldTypes() {
        log.debug("Fetching all form field types from the database");
        List<FormFieldTypeEntity> entities = formFieldTypeRepository.findAll();
        return FormFieldTypeMapper.toDtoList(entities);
    }

    /**
     * Retrieves only the active form field types.
     * * @return List of active FormFieldTypeDto
     */
    @Transactional(readOnly = true)
    public List<FormFieldTypeDto> getActiveFormFieldTypes() {
        log.debug("Fetching all ACTIVE form field types");
        
        // Filtering in memory is fine for small lookup tables. 
        // If this table grows large, consider adding a custom query to your repository: 
        // List<FormFieldTypeEntity> findByIsActiveTrue();
        List<FormFieldTypeEntity> activeEntities = formFieldTypeRepository.findAll()
                .stream()
                .filter(entity -> Boolean.TRUE.equals(entity.getIsActive()))
                .collect(Collectors.toList());
                
        return FormFieldTypeMapper.toDtoList(activeEntities);
    }
}
