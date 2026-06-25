package rajeev.binary.teams.admin.subscription.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import rajeev.binary.teams.admin.subscription.dto.SubscriptionAdminDto;
import rajeev.binary.teams.admin.subscription.mapper.SubscriptionAdminMapper;
import rajeev.binary.teams.admin.subscription.specification.SubscriptionAdminSpecification;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;
import rajeev.binary.teams.subscription.repository.SubscriptionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionAdminService {

    private final SubscriptionRepository subscriptionRepository;

    public List<SubscriptionAdminDto> findSubscription(Long id){

        Specification<SubscriptionEntity> spec = SubscriptionAdminSpecification.subscription(id);
        List<SubscriptionEntity> subscriptions = subscriptionRepository.findAll(spec);
        return SubscriptionAdminMapper.toDtoList(subscriptions);
    }
}
