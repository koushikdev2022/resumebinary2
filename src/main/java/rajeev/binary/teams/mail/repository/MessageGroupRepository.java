package rajeev.binary.teams.mail.repository;

import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import rajeev.binary.teams.mail.dto.InboxThreadDTO;
import rajeev.binary.teams.mail.entity.MassageGroupEntity;

import java.util.List;
import java.util.Optional;

public interface MessageGroupRepository extends JpaRepository<MassageGroupEntity,Long>, JpaSpecificationExecutor<MassageGroupEntity> {
    Optional<MassageGroupEntity> findByUniqueCode(String uniqueCode);

    @Query("SELECT new rajeev.binary.teams.mail.dto.InboxThreadDTO(" +
            "mg.id, mg.workspaceId, mg.formId, mg.candidateEmail, c.fullName, m.content, m.sentAt, m.senderType) " +
            "FROM MassageGroupEntity mg " +
            "LEFT JOIN CandidateEntity c ON mg.candidateEmail = c.email " +
            "LEFT JOIN MessageEntity m ON m.messageGroupId = mg.id " +
            "WHERE mg.workspaceId = :workspaceId " +
            "AND m.id = (SELECT MAX(m2.id) FROM MessageEntity m2 WHERE m2.messageGroupId = mg.id) " +
            "ORDER BY m.sentAt DESC")
    List<InboxThreadDTO> getInboxThreadsForWorkspace(@Param("workspaceId") Long workspaceId);
}
