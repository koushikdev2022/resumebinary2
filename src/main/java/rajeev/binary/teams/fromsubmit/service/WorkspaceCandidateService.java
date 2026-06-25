package rajeev.binary.teams.fromsubmit.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.form.repository.FormFieldRepository;
import rajeev.binary.teams.form.repository.FormFieldTypeRepository;
import rajeev.binary.teams.form.repository.FormRepository;
import rajeev.binary.teams.fromsubmit.dto.CandidateDto;
import rajeev.binary.teams.fromsubmit.dto.CandidateSearchDto;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.mapper.CandidateMapper;
import rajeev.binary.teams.fromsubmit.repository.CandidateRepository;
import rajeev.binary.teams.fromsubmit.repository.FormSubmissionAnswerRepository;
import rajeev.binary.teams.fromsubmit.repository.FormSubmissionRepository;
import rajeev.binary.teams.fromsubmit.specification.WorkspaceCandidateListSpecification;
import rajeev.binary.teams.fromsubmit.specification.WorkspaceSpecification;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;
import rajeev.binary.teams.workspace.mapper.WorkspaceMapper;
import rajeev.binary.teams.workspace.repository.WorkspaceRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WorkspaceCandidateService {


    private final FormSubmissionRepository formSubmissionRepository;
    private final CandidateRepository candidateRepository;
    private final FormSubmissionAnswerRepository formSubmissionAnswerRepository;
    private final FormRepository formRepository;
    private final FormFieldRepository formFieldRepository;
    private final FormFieldTypeRepository formFieldTypeRepository;
    private final WorkspaceRepository workspaceRepository;


    @Transactional(readOnly = true)
    public List<CandidateDto> list(CandidateSearchDto candidateSearchDto, Long id){
        if(candidateSearchDto.getWorkspaceId() != null){
            Optional<WorkspaceEntity> workSpaceData = workspaceRepository.findByIdAndOrganizationId(candidateSearchDto.getWorkspaceId(),id);
            if(workSpaceData.isEmpty()){
                throw new RuntimeException("Workspace not found");
            }
        }
        Specification<CandidateEntity> spec = WorkspaceCandidateListSpecification.findAllDataWorksSpace(candidateSearchDto);
        List<CandidateEntity> Candidate = candidateRepository.findAll(spec);
        return Candidate.stream().map(data-> CandidateMapper.toDtoList(data)).toList();

    }

    @Transactional(readOnly = true)
    public WorkspaceDto workspaceCandidateList(Long id){
        Specification<WorkspaceEntity> spec = WorkspaceSpecification.workspaceCandidateListSpecification(id);
        Optional<WorkspaceEntity> workspaceEntityData = workspaceRepository.findOne(spec);
        if(workspaceEntityData.isEmpty()){
            throw new RuntimeException("Workspace not found" + id);
        }
        WorkspaceEntity workspaceEntity = workspaceEntityData.get();
        return WorkspaceMapper.toDtoCandidate(workspaceEntity);
    }


}
