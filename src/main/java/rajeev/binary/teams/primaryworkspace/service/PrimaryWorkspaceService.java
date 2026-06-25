package rajeev.binary.teams.primaryworkspace.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;
import rajeev.binary.teams.primaryworkspace.repositroy.PrimaryWorkspaceRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PrimaryWorkspaceService {

    private  final PrimaryWorkspaceRepository primaryWorkspaceRepository;

    @Transactional
    public void saveToTheTable(Long userId,Long id){
        Optional<PrimaryWorkspaceEntity> primaryWorkspaceEntityData = primaryWorkspaceRepository.findByOrganizationId(userId);
        if(primaryWorkspaceEntityData.isPresent()){
            primaryWorkspaceEntityData.get().setWorkspaceId(id);
        }else{
            PrimaryWorkspaceEntity primaryWorkspaceEntity = PrimaryWorkspaceEntity.builder()
                    .organizationId(userId)
                    .workspaceId(id)
                    .build();
            primaryWorkspaceRepository.save(primaryWorkspaceEntity);
        }
    }
}
