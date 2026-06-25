package rajeev.binary.teams.mail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rajeev.binary.teams.mail.entity.MessageEntity;

import java.util.List;

public interface MessageRepository extends JpaRepository<MessageEntity,Long> {
    List<MessageEntity> findByMessageGroupIdOrderBySentAtAsc(Long messageGroupId);
}
