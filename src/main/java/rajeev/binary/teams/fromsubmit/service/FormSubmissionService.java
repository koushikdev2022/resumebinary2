package rajeev.binary.teams.fromsubmit.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.form.entity.FormEntity;
import rajeev.binary.teams.form.entity.FormFieldEntity;
import rajeev.binary.teams.form.entity.FormFieldTypeEntity;
import rajeev.binary.teams.form.repository.FormFieldRepository;
import rajeev.binary.teams.form.repository.FormFieldTypeRepository;
import rajeev.binary.teams.form.repository.FormRepository;
import rajeev.binary.teams.fromsubmit.dto.*;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionAnswerEntity;
import rajeev.binary.teams.fromsubmit.entity.FormSubmissionEntity;
import rajeev.binary.teams.fromsubmit.repository.CandidateRepository;
import rajeev.binary.teams.fromsubmit.repository.FormSubmissionAnswerRepository;
import rajeev.binary.teams.fromsubmit.repository.FormSubmissionRepository;
import rajeev.binary.teams.fromsubmit.specification.FormSubmissionSpecification;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;


@Slf4j
@Service
@RequiredArgsConstructor
public class FormSubmissionService {

    private final String UPLOAD_DIR = "public/uploads/videos/";

    private final FormSubmissionRepository formSubmissionRepository;
    private final CandidateRepository candidateRepository;
    private final FormSubmissionAnswerRepository formSubmissionAnswerRepository;
    private final FormRepository formRepository;
    private final FormFieldRepository formFieldRepository;
    private final FormFieldTypeRepository formFieldTypeRepository;


    @Transactional
    @Caching(
            // 1. CACHEABLE: Checks Redis first. If found, returns it. If not, runs method and caches result.
            cacheable = {
                    @Cacheable(
                            value = "singleFormSubmission",
                            key = "#requestCandidateDto.email + '_' + #requestCandidateDto.requestFormSubmissionDto.formId"
                    )
            },
            // 2. EVICT: Clears a separate cache (e.g., a master list of all submissions) so it refreshes next time.
            evict = {
                    @CacheEvict(
                            value = "allFormSubmissionsList",
                            allEntries = true
                    )
            }
    )
    public Map<String,Object> saveAns(RequestCandidateDto requestCandidateDto) {
        Map<String,Object> result = new HashMap<>();

        Specification<FormSubmissionEntity> spec = FormSubmissionSpecification
                .getFormWithAllDetails(requestCandidateDto.getEmail(), requestCandidateDto.getRequestFormSubmissionDto().getFormId());

        Optional<FormEntity> formEntity = formRepository.findById(requestCandidateDto.getRequestFormSubmissionDto().getFormId());
        if (!formEntity.isPresent()) {
            throw new RuntimeException("Form id not exists data problem");
        }


        Optional<FormSubmissionEntity> formSubmissionEntityDetails = formSubmissionRepository.findOne(spec);
        if (formSubmissionEntityDetails.isPresent()) {
            FormSubmissionEntity fetchedSubmission = formSubmissionEntityDetails.get();


            CandidateEntity fetchedCandidate = fetchedSubmission.getCandidate();


            List<FormSubmissionAnswerDto> mappedAnswerDtos = new ArrayList<>();


            for (FormSubmissionAnswerEntity entity : fetchedSubmission.getFormSubmissionAnswer()) {
                mappedAnswerDtos.add(FormSubmissionAnswerDto.builder()
                        .id(entity.getId())
                        .fieldId(entity.getFieldId())
                        .submissionId(entity.getSubmissionId())
                        .textValue(entity.getTextValue())
                        .numberValue(entity.getNumberValue())
                        .dateValue(entity.getDateValue() != null ? entity.getDateValue() : null)
                        .imageUrl(entity.getImageUrl())
                        .videoUrl(entity.getVideoUrl())
                        .build());
            }


            FormSubmissionDto submissionDto = FormSubmissionDto.builder()
                    .id(fetchedSubmission.getId())
                    .formId(fetchedSubmission.getFormId())
                    .candidateId(fetchedSubmission.getCandidateId()) // Or fetchedCandidate.getId()
                    .isActive(fetchedSubmission.getIsActive())
                    .formSubmissionAnswerDto(mappedAnswerDtos) // Attach the mapped answers
                    .build();

            List<FormSubmissionDto> submissionList = new ArrayList<>();
            submissionList.add(submissionDto);

            CandidateDto candidateReturnData =  CandidateDto.builder()
                    .id(fetchedCandidate.getId())
                    .fullName(fetchedCandidate.getFullName())
                    .email(fetchedCandidate.getEmail())
                    .isActive(fetchedCandidate.getIsActive())
                    .formSubmissionDto(submissionList) // Attach the submission list
                    .build();
            result.put("data", candidateReturnData);
            result.put("alreadySaved", true);
            return result;
        }

        Optional<CandidateEntity> findCandidate = candidateRepository.findByEmail(requestCandidateDto.getEmail());
        CandidateEntity savedCandidate;
        if(findCandidate.isPresent()) {
            savedCandidate = findCandidate.get();
        }else{
            CandidateEntity candidateEntityForSave = CandidateEntity.builder()
                    .email(requestCandidateDto.getEmail())
                    .fullName(requestCandidateDto.getFullName())
                    .isActive(true)
                    .build();
            savedCandidate = candidateRepository.save(candidateEntityForSave);
        }
        // 4. Save Submission Entity
        FormSubmissionEntity formSubmissionEntityData = FormSubmissionEntity.builder()
                .formId(requestCandidateDto.getRequestFormSubmissionDto().getFormId())
                .candidateId(savedCandidate.getId())
                .isActive(true)
                .build();
        FormSubmissionEntity savedSubmission = formSubmissionRepository.save(formSubmissionEntityData);

        // 5. Process Answers
        List<RequestSubmissionAnsDto> ansInput = requestCandidateDto.getRequestFormSubmissionDto().getRequestSubmissionAnsDto();
        List<FormSubmissionAnswerDto> savedAnswerDtos = new ArrayList<>();

        if (!ansInput.isEmpty()) {
            List<FormSubmissionAnswerEntity> entitiesToSave = new ArrayList<>();

            for (RequestSubmissionAnsDto loopDto : ansInput) {
                Optional<FormFieldEntity> fieldData = formFieldRepository.findById(loopDto.getFieldId());
                if (fieldData.isPresent()) {
                    Long fieldTypeId = fieldData.get().getFieldTypeId();
                    String shortCode = formFieldTypeRepository.findById(fieldTypeId)
                            .map(FormFieldTypeEntity::getCode).orElse("");

                    FormSubmissionAnswerEntity.FormSubmissionAnswerEntityBuilder builder = FormSubmissionAnswerEntity.builder()
                            .submissionId(savedSubmission.getId())
                            .fieldId(loopDto.getFieldId());

                    if (loopDto.getAns() != null && !loopDto.getAns().trim().isEmpty()) {
                        switch (shortCode) {
                            case "SHORT_TEXT": case "LONG_TEXT": case "EMAIL":
                            case "PHONE": case "SELECT": case "RADIO":
                            case "CHECKBOX": case "MULTI_SELECT":
                                builder.textValue(loopDto.getAns()); break;
                            case "NUMBER":
                                builder.numberValue(new BigDecimal(loopDto.getAns())); break;
                            case "DATE":
                                builder.dateValue(LocalDate.parse(loopDto.getAns())); break;
                            case "FILE":
                                builder.imageUrl(loopDto.getAns()); break;
                            case "VIDEO":
                                builder.videoUrl(loopDto.getAns()); break;
                        }
                    }
                    entitiesToSave.add(builder.build());
                }
            }

            if (!entitiesToSave.isEmpty()) {
                List<FormSubmissionAnswerEntity> savedEntities = formSubmissionAnswerRepository.saveAll(entitiesToSave);

                // 6. Map Saved Entities back to DTOs for the Response
                for (FormSubmissionAnswerEntity entity : savedEntities) {
                    savedAnswerDtos.add(FormSubmissionAnswerDto.builder()
                            .id(entity.getId())
                            .fieldId(entity.getFieldId())
                            .submissionId(entity.getSubmissionId())
                            .textValue(entity.getTextValue())
                            .numberValue(entity.getNumberValue())
                            .dateValue(entity.getDateValue() != null ? entity.getDateValue() : null)
                            .imageUrl(entity.getImageUrl())
                            .videoUrl(entity.getVideoUrl())
                            .build());
                }
            }
        }

        // 7. Assemble Final Response DTO
        FormSubmissionDto submissionDto = FormSubmissionDto.builder()
                .id(savedSubmission.getId())
                .formId(savedSubmission.getFormId())
                .candidateId(savedSubmission.getCandidateId())
                .isActive(savedSubmission.getIsActive())
                .formSubmissionAnswerDto(savedAnswerDtos) // Attach the mapped answers here
                .build();

        List<FormSubmissionDto> submissionList = new ArrayList<>();
        submissionList.add(submissionDto);

        CandidateDto candidateReturnData =CandidateDto.builder()
                .id(savedCandidate.getId())
                .fullName(savedCandidate.getFullName())
                .email(savedCandidate.getEmail())
                .isActive(savedCandidate.getIsActive())
                .formSubmissionDto(submissionList)
                .build();

        result.put("data", candidateReturnData);
        result.put("alreadySaved", false);
        return result;
    }
    @Transactional
    @Caching(evict = {
            // 1. Evict the specific candidate's form submission cache
            @CacheEvict(
                    value = "singleFormSubmission",
                    key = "#email + '_' + #formId"
            ),
            // 2. Evict the master list (so any admin dashboards/pagination update immediately)
            @CacheEvict(
                    value = "allFormSubmissionsList",
                    allEntries = true
            )
    })
    public String storeVideo(InputStream inputStream, String originalFileName, Long submissionId, Long fieldId,String email,Long formId) throws IOException {

        // 1. Generate a clean, unique filename
        String fileName = System.currentTimeMillis() + "_" + originalFileName;

        // 2. Build the path: public/uploads/videos/{submissionId}/{fileName}
        // Using .resolve() is safer than "+" because it handles slashes automatically
        Path targetPath = Paths.get(UPLOAD_DIR)
                .resolve(submissionId.toString())
                .resolve(fileName);

        Path parentDirectory = targetPath.getParent();

        // 3. SAFETY CHECK: Create the parent directories (submissionId folder)
        if (parentDirectory != null && Files.notExists(parentDirectory)) {
            Files.createDirectories(parentDirectory);
            log.info("Created directory: {}", parentDirectory);
        }

        // 4. PREVENT FOLDER ERROR: If a folder already exists with this filename, delete it
        if (Files.exists(targetPath) && Files.isDirectory(targetPath)) {
            log.warn("Found a folder where a file should be. Deleting folder: {}", targetPath);
            Files.delete(targetPath);
        }

        // 5. STREAMING LOGIC: Move bytes from network to disk in 64KB chunks
        try (OutputStream outputStream = new FileOutputStream(targetPath.toFile())) {
            byte[] buffer = new byte[1024 * 64];
            int bytesRead;
            long totalUploaded = 0;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
                totalUploaded += bytesRead;

                // Log progress every 1 GB to monitor the 10GB upload
                if (totalUploaded % (1024 * 1024 * 1024) == 0) {
                    log.info("Submission {}: {} GB saved to disk", submissionId, totalUploaded / (1024 * 1024 * 1024));
                }
            }
            log.info("Upload complete for Submission {}. Total size: {} bytes", submissionId, totalUploaded);
        } catch (IOException e) {
            log.error("Failed to write video file for submission {}: {}", submissionId, e.getMessage());
            throw e;
        }
        String dbUrl = "public/uploads/videos/" + submissionId + "/" + fileName;
        FormSubmissionAnswerEntity formSubmissionAnswerEntity = FormSubmissionAnswerEntity.builder()
                .fieldId(fieldId)
                .submissionId(submissionId)
                .imageUrl(dbUrl)
                .build();
        formSubmissionAnswerRepository.save(formSubmissionAnswerEntity);
        return dbUrl;
    }

    @Transactional
    @Caching(evict = {
            // 1. Evict the specific candidate's form submission cache
            @CacheEvict(
                    value = "singleFormSubmission",
                    key = "#email + '_' + #formId"
            ),
            // 2. Evict the master list (so any admin dashboards/pagination update immediately)
            @CacheEvict(
                    value = "allFormSubmissionsList",
                    allEntries = true
            )
    })
    public String storeMedia(InputStream inputStream, String originalName, Long submissionId, Long fieldId, String mediaType,String email,Long formId) throws IOException {
        String sanitizedName = originalName.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
        String uniqueName = System.currentTimeMillis() + "_" + sanitizedName;

        // Path logic: public/uploads/images/14/unique_image.jpg
        Path targetPath = Paths.get(UPLOAD_DIR)
                .resolve(mediaType)
                .resolve(submissionId.toString())
                .resolve(uniqueName);

        Files.createDirectories(targetPath.getParent());

        // Stream bytes to disk (Safe for 1GB RAM)
        try (OutputStream outputStream = new FileOutputStream(targetPath.toFile())) {
            byte[] buffer = new byte[1024 * 64];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }

        // Save the path starting with 'public/' to the DB
        String dbUrl = "public/uploads/" + mediaType + "/" + submissionId + "/" + uniqueName;

        FormSubmissionAnswerEntity entity = FormSubmissionAnswerEntity.builder()
                .submissionId(submissionId)
                .fieldId(fieldId)
                .videoUrl(dbUrl) // Or dynamic field mapping
                .build();
        formSubmissionAnswerRepository.save(entity);

        return dbUrl;
    }
}
