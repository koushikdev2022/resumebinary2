package rajeev.binary.teams.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import rajeev.binary.teams.subscription.entity.SubscriptionEntity;

import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<SubscriptionEntity, Long>, JpaSpecificationExecutor<SubscriptionEntity> {

    Optional<SubscriptionEntity> findByRazorpaySubscriptionId(String razorpaySubscriptionId);
    Optional<SubscriptionEntity> findByOrganizationIdAndStatus(Long organizationId, String status);
}
