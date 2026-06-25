package rajeev.binary.teams.form.service;


import lombok.RequiredArgsConstructor;
//PAGINATION IMPORT
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
//END
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.form.dto.FormDto;
import rajeev.binary.teams.form.dto.FormFieldDto;
import rajeev.binary.teams.form.dto.FormFieldOptionDto;
import rajeev.binary.teams.form.dto.FromImageDataDto;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.form.entity.FormFieldOptionEntity;
import rajeev.binary.teams.form.mapper.FormFieldMapper;
import rajeev.binary.teams.form.mapper.FormFieldOptionMapper;
import rajeev.binary.teams.form.mapper.FormMapper;
import rajeev.binary.teams.form.projection.formdataprojection.FormProjection;
import rajeev.binary.teams.form.repository.FormFieldOptionRepository;
import rajeev.binary.teams.form.repository.FormFieldRepository;
import rajeev.binary.teams.form.repository.FormFieldTypeRepository;
import rajeev.binary.teams.form.repository.FormRepository;
import rajeev.binary.teams.form.specification.FormSpecifications;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FromService {

    private final FormFieldRepository formFieldRepository;
    private final FormRepository formRepository;
    private final FormFieldOptionRepository formFieldOptionRepository;
    private final FormFieldTypeRepository formFieldTypeRepository;

    @Transactional
    @CacheEvict(value = "formCache", allEntries = true)
    public String saveUpdate(FormDto formDto) {
        Long formId ;
        String link;
        if(formDto.getId() != null) {
            Optional<FormEntity> data = formRepository.findById(formDto.getId());
            if(data.isPresent()) {

                data.get().setTitle(formDto.getTitle());
                data.get().setDescription(formDto.getDescription());
//                data.get().setPublicSlug(slug);
                data.get().setIsActive(true);
                data.get().setCreatedBy(1L);
                FormEntity entity = formRepository.save(data.get());
                formId = entity.getId();
                link = entity.getPublicSlug();
            }else{
                String cleanTitle = formDto.getTitle().toLowerCase().replace(" ", "_");
                String slug = formDto.getWorkspaceId() + "/" + cleanTitle + "/" + System.currentTimeMillis();
                FormEntity newsave = FormMapper.toEntity(formDto);
                newsave.setTitle(formDto.getTitle());
                newsave.setDescription(formDto.getDescription());
                newsave.setPublicSlug(slug);
                newsave.setIsActive(true);
                newsave.setCreatedBy(1L);
                FormEntity entity = formRepository.save(newsave);
                formId = entity.getId();
                link = entity.getPublicSlug();
            }
        }else{
            String cleanTitle = formDto.getTitle().toLowerCase().replace(" ", "_");
            String slug = formDto.getWorkspaceId() + "/" + cleanTitle + "/" + System.currentTimeMillis();
            FormEntity savenewData = FormMapper.toEntity(formDto);
            savenewData.setTitle(formDto.getTitle());
            savenewData.setDescription(formDto.getDescription());
            savenewData.setPublicSlug(slug);
            savenewData.setIsActive(true);
            savenewData.setCreatedBy(1L);
            FormEntity entity = formRepository.save(savenewData);
            formId = entity.getId();
            link = entity.getPublicSlug();
        }
        if(formDto.getFields() != null) {
            for(FormFieldDto formFieldDto : formDto.getFields()) {
                Long formFieldId;

                if(formFieldDto.getId() != null) {
                    Optional<FormFieldEntity> data = formFieldRepository.findById(formFieldDto.getId());
                    if(data.isPresent()) {
                        data.get().setFormId(formId);
                        data.get().setIsActive(true);
                        data.get().setFieldTypeId(formFieldDto.getFieldTypeId());
                        data.get().setLabel(formFieldDto.getLabel());
                        data.get().setPlaceholder(formFieldDto.getPlaceholder());
                        data.get().setIsRequired(formFieldDto.getIsRequired());
                        data.get().setSortOrder(1);
                        formFieldId =  formFieldRepository.save(data.get()).getId();
                    }else{
                        FormFieldEntity formFieldEntity = FormFieldMapper.toEntity(formFieldDto);
                        formFieldEntity.setFormId(formId);
                        formFieldEntity.setIsActive(true);
                        formFieldEntity.setSortOrder(1);
                        formFieldId =  formFieldRepository.save(formFieldEntity).getId();
                    }
                }else{
                    FormFieldEntity formFieldEntity = FormFieldMapper.toEntity(formFieldDto);
                    formFieldEntity.setFormId(formId);
                    formFieldEntity.setIsActive(true);
                    formFieldId =  formFieldRepository.save(formFieldEntity).getId();
                }
                if(formFieldDto.getOptions() != null) {
                    for(FormFieldOptionDto formFieldOptionDto : formFieldDto.getOptions()) {
                        Long formFieldOptionId;
                        if(formFieldOptionDto.getId() != null) {
                            Optional<FormFieldOptionEntity> data = formFieldOptionRepository.findById(formFieldOptionDto.getId());
                            if(data.isPresent()) {
                                data.get().setFieldId(formFieldId);
                                data.get().setIsActive(true);
                                data.get().setOptionLabel(formFieldOptionDto.getOptionLabel());
                                data.get().setSortOrder(1);
                                formFieldOptionId =   formFieldOptionRepository.save(data.get()).getId();
                            }else{
                                FormFieldOptionEntity saveData = FormFieldOptionMapper.toEntity(formFieldOptionDto);
                                saveData.setFieldId(formFieldId);
                                saveData.setSortOrder(1);
                                formFieldOptionId =   formFieldOptionRepository.save(saveData).getId();
                            }
                        }else{
                            FormFieldOptionEntity saveData = FormFieldOptionMapper.toEntity(formFieldOptionDto);
                            saveData.setFieldId(formFieldId);
                            saveData.setSortOrder(1);
                            formFieldOptionId =   formFieldOptionRepository.save(saveData).getId();
                        }
                    }
                }

            }
        }

        return link;
    }

//    public List<FormDto> dataReturn(Long workspaceId,Long formId,int page,int pageSize){
//        Specification<FormEntity> spec = FormSpecifications.getFormWithAllDetails(workspaceId, formId);
//        List<FormProjection> projectionOpt = formRepository.findBy(spec,
//                fluentQuery -> fluentQuery.as(FormProjection.class).all()
//        );
//        System.out.println(projectionOpt+"projectionOpt");
//        return projectionOpt.stream().map(c->FormMapper.ptojectionToDto(c)).collect(Collectors.toList());
//    }
    @Transactional(readOnly = true)
    // @Cacheable(value = "formCache", key = "#workspaceId + '-' + #formId + '-' + #page + '-' + #size")
    public Page<FormDto> dataReturn(Long workspaceId, Long formId, int page, int size) {
        // 1. Create Pageable object (sorting by id descending to show newest first)
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        // 2. Get the Specification
        Specification<FormEntity> spec = FormSpecifications.getFormWithAllDetails(workspaceId, formId);

        // 3. Use the fluent API with .page(pageable)
        Page<FormProjection> projectionPage = formRepository.findBy(spec,
                fluentQuery -> fluentQuery.as(FormProjection.class).page(pageable)
        );

        // 4. Map the Page of Projections to a Page of DTOs
        return projectionPage.map(FormMapper::ptojectionToDto);
    }
    @Transactional(readOnly = true)
    @Cacheable(value = "formCache",key="#slug")
    public FormDto slug(String slug) {
        Specification<FormEntity> spec = FormSpecifications.getFormWithSlug(slug);
        Optional<FormProjection> projectionOpt = formRepository.findBy(spec,
                fluentQuery -> fluentQuery.as(FormProjection.class).first()
        );
        System.out.println(projectionOpt+"projectionOpt");
        return FormMapper.ptojectionToDto(projectionOpt.orElse(null));
    }

    @Transactional(readOnly = true)
    public FormDto getFormById(Long id) {
        Specification<FormEntity> spec = FormSpecifications.getFormWithAllDetails(null, id);
        Optional<FormProjection> projectionOpt = formRepository.findBy(spec,
                fluentQuery -> fluentQuery.as(FormProjection.class).first()
        );
        return FormMapper.ptojectionToDto(projectionOpt.orElse(null));
    }

    @Transactional
    public void updateImage(FromImageDataDto fromImageDataDto) {
        Optional<FormEntity> fromData = formRepository.findById(fromImageDataDto.getId());
        if (fromData.isEmpty()) {
            throw new RuntimeException("form not found");
        }
        FormEntity frm = fromData.get();

        String fullUrl = fromImageDataDto.getImage();
        String s3KeyPath = extractS3Key(fullUrl);

        // Saves only "uploads/iksen23@yopmail.com/7838f813-ff43-4451-afc5-2ff5f855fb1e.png" to DB
        frm.setImage(s3KeyPath);
        formRepository.save(frm);
    }


    private String extractS3Key(String urlString) {
        if (urlString == null || urlString.isEmpty()) {
            return urlString;
        }
        try {
            URI uri = new URI(urlString);
            String path = uri.getPath();

            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            return path;
        } catch (Exception e) {
            return urlString;
        }
    }
}
