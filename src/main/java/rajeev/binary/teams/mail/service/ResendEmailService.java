package rajeev.binary.teams.mail.service;


import com.resend.Resend;
import com.resend.core.exception.ResendException;

import com.resend.services.emails.model.CreateEmailOptions;
import com.resend.services.emails.model.CreateEmailResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rajeev.binary.teams.fromsubmit.entity.CandidateEntity;
import rajeev.binary.teams.fromsubmit.repository.CandidateRepository;
import rajeev.binary.teams.mail.dto.InboundEmailEventDTO;
import rajeev.binary.teams.mail.dto.InboxThreadDTO;
import rajeev.binary.teams.mail.entity.MassageGroupEntity;
import rajeev.binary.teams.mail.entity.MessageEntity;
import rajeev.binary.teams.mail.repository.MessageGroupRepository;
import rajeev.binary.teams.mail.repository.MessageRepository;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResendEmailService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${resend.api.key}")
    private String resendApiKey;

    private static final String INBOUND_TOPIC = "inbound-emails-topic";

    private final MessageGroupRepository messageGroupRepository;

    private final MessageRepository messageRepository;

    private final SimpMessagingTemplate messagingTemplate;

    private final CandidateRepository candidateRepository;

    public List<InboxThreadDTO> getInboxThreadsForWorkspace(Long workspaceId) {
        // 1. Get the list from the database
        List<InboxThreadDTO> threads = messageGroupRepository.getInboxThreadsForWorkspace(workspaceId);

        // 2. 🚀 BULLETPROOF FIX: Find the Candidate Name and attach it to the thread
        for (InboxThreadDTO thread : threads) {
            // If the SQL query failed to grab the name, fetch it manually
            if (thread.getCandidateName() == null || thread.getCandidateName().trim().isEmpty()) {

                Optional<CandidateEntity> candidateOpt = candidateRepository.findFirstByEmailIgnoreCase(thread.getCandidateEmail());

                // If candidate is found in the DB, set their full name!
                candidateOpt.ifPresent(candidate -> thread.setCandidateName(candidate.getFullName()));
            }
        }

        return threads;
    }

    /**
     * Service method to get the full conversation history for the middle screen
     * when a candidate is clicked.
     */
    public List<MessageEntity> findByMessageGroupIdOrderBySentAtAsc(Long messageGroupId) {
        return messageRepository.findByMessageGroupIdOrderBySentAtAsc(messageGroupId);
    }


    @Transactional
    public void sendReplyToCandidate(String candidateEmail, String messageBody, Long workspaceId,Long formId) {

        Resend resend = new Resend(resendApiKey);

        String cleanEmail = candidateEmail.split("@")[0];

        String uniqueReplyAddress = "reply-" + workspaceId + "-" + formId + "-" + cleanEmail + "@bestworks.cloud";
        CreateEmailOptions params = CreateEmailOptions.builder()
                // Change from "onboarding@resend.dev" to this:
                .from("inbox@bestworks.cloud")
                .to(candidateEmail)
                .subject("New message regarding your application")
                .html("<p>" + messageBody + "</p>")
                .replyTo(uniqueReplyAddress)
                .build();

        Optional<MassageGroupEntity> messageGroupEntity = messageGroupRepository.findByUniqueCode(uniqueReplyAddress);
        Long id;
        if(messageGroupEntity.isPresent()) {
            id =  messageGroupEntity.get().getId();
        }else{
            MassageGroupEntity  massageGroupEntity = MassageGroupEntity.builder()
                    .candidateEmail(candidateEmail)
                    .formId(formId)
                    .workspaceId(workspaceId)
                    .uniqueCode(uniqueReplyAddress)
                    .build();
            id =  messageGroupRepository.save(massageGroupEntity).getId();
        }
        MessageEntity entity = MessageEntity.builder()
                .messageGroupId(id)
                .content(messageBody)
                .senderType("SEND")
                .sentAt(LocalDateTime.now())
                .build();
        messageRepository.save(entity);
        messagingTemplate.convertAndSend(
                "/topic/workspace/" + workspaceId,
                entity
        );
        try {
            CreateEmailResponse data = resend.emails().send(params);
            System.out.println("Email sent successfully! ID: " + data.getId());
        } catch (ResendException e) {
            e.printStackTrace();
        }


    }
//    public void fetchAndProcessIncomingMessage(String emailId, String fromEmail, String toUniqueCode) {
//        try {
//            // 1. Hit the specific INBOUND API endpoint (Solves the 404 Not Found error)
//            String url = "https://api.resend.com/emails/receiving/" + emailId;
//
//            // 2. Set up the security headers with your Full Access API Key
//            HttpHeaders headers = new HttpHeaders();
//            headers.set("Authorization", "Bearer " + resendApiKey);
//            headers.set("User-Agent", "Spring-Boot-App/1.0");
//
//            HttpEntity<Void> entity = new HttpEntity<>(headers);
//            RestTemplate restTemplate = new RestTemplate();
//
//            // 3. Make the direct GET request
//            ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
//            Map<String, Object> responseBody = response.getBody();
//
//            // 4. Extract the message body safely
//            String content = "No readable content found";
//            if (responseBody != null) {
//                if (responseBody.get("text") != null && !String.valueOf(responseBody.get("text")).equalsIgnoreCase("null")) {
//                    content = String.valueOf(responseBody.get("text"));
//                } else if (responseBody.get("html") != null && !String.valueOf(responseBody.get("html")).equalsIgnoreCase("null")) {
//                    content = String.valueOf(responseBody.get("html"));
//                }
//            }
//
//            // 5. Clean the text to remove old email history (Gmail/Outlook quoted text)
//            content = cleanEmailContent(content);
//
//            System.out.println("✅ Successfully fetched and cleaned INBOUND content: " + content);
//
//            // 6. Save to your MySQL database
//            processIncomingWebhook(fromEmail, toUniqueCode, content);
//
//        } catch (Exception e) {
//            System.err.println("❌ Error fetching INBOUND email content: " + e.getMessage());
//        }
//    }
        public void fetchAndProcessIncomingMessage(String emailId, String fromEmail, String toUniqueCode) {
            try {
                String url = "https://api.resend.com/emails/receiving/" + emailId;

                HttpHeaders headers = new HttpHeaders();
                headers.set("Authorization", "Bearer " + resendApiKey);
                headers.set("User-Agent", "Spring-Boot-App/1.0");

                HttpEntity<Void> entity = new HttpEntity<>(headers);
                RestTemplate restTemplate = new RestTemplate();

                ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
                Map<String, Object> responseBody = response.getBody();

                String rawContent = "No readable content found";
                if (responseBody != null) {
                    if (responseBody.get("text") != null && !String.valueOf(responseBody.get("text")).equalsIgnoreCase("null")) {
                        rawContent = String.valueOf(responseBody.get("text"));
                    } else if (responseBody.get("html") != null && !String.valueOf(responseBody.get("html")).equalsIgnoreCase("null")) {
                        rawContent = String.valueOf(responseBody.get("html"));
                    }
                }

                // 🚀 Publish raw data DIRECTLY to Kafka (No Database saving here!)
                InboundEmailEventDTO event = new InboundEmailEventDTO(fromEmail, toUniqueCode, rawContent);
                kafkaTemplate.send(INBOUND_TOPIC, toUniqueCode, event);

                System.out.println("🚀 Webhook data published to Kafka topic: " + INBOUND_TOPIC);

            } catch (Exception e) {
                System.err.println("❌ Error fetching INBOUND email content: " + e.getMessage());
            }
        }
    /**
     * Saves the extracted reply into the database attached to the correct MessageGroup
     */
//    @Transactional
//    public void processIncomingWebhook(String fromEmail, String toUniqueCode, String content) {
//        // Find the specific conversation thread
//        Optional<MassageGroupEntity> groupOpt = messageGroupRepository.findByUniqueCode(toUniqueCode);
//
//        if (groupOpt.isPresent()) {
//            MassageGroupEntity group = groupOpt.get();
//
//            // Create the new message entity
//            MessageEntity reply = MessageEntity.builder()
//                    .messageGroupId(group.getId())
//                    .content(content)
//                    .senderType("CANDIDATE")
//                    .sentAt(LocalDateTime.now()) // Uses your local Java time!
//                    .build();
//
//            // Save to the DB
//            messageRepository.save(reply);
//            System.out.println("💾 Reply saved to DB for Group ID: " + group.getId());
//        } else {
//            System.out.println("⚠️ Could not find MessageGroup for unique code: " + toUniqueCode);
//        }
//    }
    @KafkaListener(topics = "inbound-emails-topic", groupId = "chat-message-processor-group")
    @Transactional
    public void consumeInboundEmail(InboundEmailEventDTO event) {
        System.out.println("🎧 KAFKA CONSUMER TRIGGERED for Code: " + event.getToUniqueCode());

        // 1. Clean the raw email content
        String cleanContent = cleanEmailContent(event.getRawContent());

        // 2. Find the Database Group
        Optional<MassageGroupEntity> groupOpt = messageGroupRepository.findByUniqueCode(event.getToUniqueCode());

        if (groupOpt.isPresent()) {
            MassageGroupEntity group = groupOpt.get();

            // 3. Save to Database
            MessageEntity reply = MessageEntity.builder()
                    .messageGroupId(group.getId())
                    .content(cleanContent)
                    .senderType("CANDIDATE")
                    .sentAt(LocalDateTime.now())
                    .build();

            messageRepository.save(reply);
            messagingTemplate.convertAndSend(
                    "/topic/workspace/" + group.getWorkspaceId(),
                    reply
            );
            System.out.println("💾 KAFKA CONSUMER: Saved clean reply to DB for Group ID: " + group.getId());

        } else {
            System.out.println("⚠️ KAFKA CONSUMER: Could not find MessageGroup for code: " + event.getToUniqueCode());
        }
    }
    /**
     * Helper Method: Cleans the email body by removing quoted history from Gmail, Outlook, etc.
     */
    /**
     * Helper Method: Cleans the email body by removing quoted history from Gmail, Outlook, etc.
     */
    /**
     * Helper Method: Cleans the email body by removing quoted history from Gmail, Outlook, etc.
     */
    private String cleanEmailContent(String rawContent) {
        if (rawContent == null) return "No readable content";

        // 1. The "s" in "(?is)" is the magic key. It tells Java to ignore hidden newlines!
        String cleanText = rawContent.split("(?is)\\s*On\\s+[a-zA-Z]{3},\\s+\\d{1,2}\\s+[a-zA-Z]{3}\\s+\\d{4}.*?wrote:")[0];

        // 2. Slice off Outlook/Yahoo's signature
        cleanText = cleanText.split("(?is)\\s*-----Original Message-----")[0];

        // 3. Slice off Outlook's alternative line signature
        cleanText = cleanText.split("_{10,}")[0];

        // 4. Sometimes email clients just use a simple date header
        cleanText = cleanText.split("(?is)\\s*On\\s+\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}")[0];

        return cleanText.trim();
    }
}
