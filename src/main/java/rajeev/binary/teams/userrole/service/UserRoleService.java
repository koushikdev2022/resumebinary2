package rajeev.binary.teams.userrole.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.userrole.dto.MasterUserRoleDto;
import rajeev.binary.teams.userrole.entity.MasterUserRoleEntity;
import rajeev.binary.teams.userrole.mapper.MasterUserRoleMapper;
import rajeev.binary.teams.userrole.repository.UserRoleRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserRoleService {

    private final UserRoleRepository userRoleRepository;

    public List<MasterUserRoleDto> list(){
            List<MasterUserRoleEntity> data = userRoleRepository.findAll();
            return MasterUserRoleMapper.toDtoList(data);
    }
}
