package rajeev.binary.teams.admin.organization.service;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.admin.organization.dto.OrganizationAdminDto;
import rajeev.binary.teams.admin.organization.mapper.OrganizationAdminMapper;
import rajeev.binary.teams.admin.organization.specification.OrganizationAdminSpecification;
import rajeev.binary.teams.admin.plan.specification.PlanAdminSpecification;
import rajeev.binary.teams.organization.entity.OrganizationEntity;
import rajeev.binary.teams.organization.repository.OrganizationRepository;
import rajeev.binary.teams.plan.entity.PlanEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrganizationAdminService {
    private final OrganizationRepository organizationRepository;

    @Transactional(readOnly = true)
    public Map<String, Object> allList(int page, int size){
        int pageIndex = (page < 1) ? 0 : page - 1;
        Pageable pageable = PageRequest.of(pageIndex, size);
        Specification<OrganizationEntity> spec = OrganizationAdminSpecification.allSpecification();
        Page<OrganizationEntity> organizationPage = organizationRepository.findAll(spec, pageable);

        List<OrganizationAdminDto> dtoList = OrganizationAdminMapper.toDtoList(organizationPage.getContent());

        Map<String, Object> result = new HashMap<>();
        result.put("content", dtoList);
        result.put("currentPage", page);
        result.put("totalItems", organizationPage.getTotalElements());
        result.put("totalPages", organizationPage.getTotalPages());
        result.put("pageSize", organizationPage.getSize());

        return result;

    }

    @Transactional
    public void update(Long id){
        Optional<OrganizationEntity> dta = organizationRepository.findById(id);
        if(dta.isEmpty()){
            throw new RuntimeException("id not found"+ id);
        }
        dta.get().setIsActive(!dta.get().getIsActive());


    }
}
