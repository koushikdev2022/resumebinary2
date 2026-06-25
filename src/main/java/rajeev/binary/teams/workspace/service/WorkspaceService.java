package rajeev.binary.teams.workspace.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;
import rajeev.binary.teams.workspace.dto.projection.WorkspaceProjectionDto;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;
import rajeev.binary.teams.workspace.mapper.WorkspaceMapper;
import rajeev.binary.teams.workspace.repository.WorkspaceRepository;
import rajeev.binary.teams.workspace.repository.specification.WorkspaceSpecifications;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WorkspaceService {

    private final WorkspaceRepository workspaceRepository;

    public WorkspaceDto createWorkspace(WorkspaceDto workspaceDto, Long id) {
        workspaceRepository.findByNameAndOrganizationId(workspaceDto.getName(),id).ifPresent(exist->{
            throw new IllegalStateException("workspace name already exists");
        });
        WorkspaceEntity workspaceEntityConvertFromDtoForSave = WorkspaceMapper.toEntity(workspaceDto);
        workspaceEntityConvertFromDtoForSave.setStatusId(0L);
        workspaceEntityConvertFromDtoForSave.setOrganizationId(id);
        workspaceEntityConvertFromDtoForSave.setCreatedBy(0L);
        workspaceEntityConvertFromDtoForSave.setPublicUrl(workspaceDto.getName());
        WorkspaceEntity save = workspaceRepository.save(workspaceEntityConvertFromDtoForSave);
        return WorkspaceMapper.toDto(save);
    }


    public List<WorkspaceDto> getAllWorkspaces(Long id) {
        Specification<WorkspaceEntity> spec = WorkspaceSpecifications.hasOrganizationId(id);
        List<WorkspaceProjectionDto> projections = workspaceRepository.findBy(spec, query ->
                query.as(WorkspaceProjectionDto.class).all()
        );
        return WorkspaceMapper.projectionToDtoList(projections);
    }

}
