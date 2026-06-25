package rajeev.binary.teams.mail.controller;



import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.mail.dto.InboxThreadDTO;
import rajeev.binary.teams.mail.dto.SendReplyRequestDto;
import rajeev.binary.teams.mail.entity.MessageEntity;
import rajeev.binary.teams.mail.service.ResendEmailService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api/inbox/candidate")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MailController {


    private final ResendEmailService resendEmailService;


    @GetMapping("/threads/{workspaceId}")
    public ResponseEntity<?> getInboxSidebar(@PathVariable Long workspaceId) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<InboxThreadDTO> threads = resendEmailService.getInboxThreadsForWorkspace(workspaceId);
            response.put("status", true);
            response.put("data", threads);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // 2. HTTP FIRST: Get full history when clicking a specific chat (Middle screen)
    @GetMapping("/history/{messageGroupId}")
    public ResponseEntity<?> getChatHistory(@PathVariable Long messageGroupId) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<MessageEntity> messages = resendEmailService.findByMessageGroupIdOrderBySentAtAsc(messageGroupId);
            response.put("status", true);
            response.put("data", messages);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    @PostMapping("/reply")
    public ResponseEntity<?> sendReply(@Valid @RequestBody SendReplyRequestDto request, BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError fieldError : bindingResult.getFieldErrors()) {
                errors.put(fieldError.getField(), fieldError.getDefaultMessage());
            }
            response.put("status", false);
            response.put("message", "Validation failed");
            response.put("errors", errors);
            return ResponseEntity.status(422).body(response);
        }
        try {
            resendEmailService.sendReplyToCandidate(
                    request.getCandidateEmail(),
                    request.getMessageBody(),
                    request.getFormId(),
                    request.getWorkspaceId()
            );

            response.put("status", true);
            response.put("message", "email send successfully");
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
    @PostMapping("/webhook")
    public ResponseEntity<Void> handleResendWebhook(@RequestBody Map<String, Object> payload) {
        System.out.println("📬 Webhook Triggered from Resend!");

        Map<String, Object> data = (Map<String, Object>) payload.get("data");

        if (data != null) {
            String fromEmail = getFirstValue(data.get("from"));
            String toUniqueCode = getFirstValue(data.get("to"));
            String emailId = String.valueOf(data.get("email_id")); // Get the Email ID

            System.out.println("Message from: " + fromEmail);
            System.out.println("Email ID to fetch: " + emailId);
            resendEmailService.fetchAndProcessIncomingMessage(emailId, fromEmail, toUniqueCode);
        }

        return ResponseEntity.ok().build();
    }

    private String getFirstValue(Object value) {
        if (value instanceof java.util.List<?>) {
            java.util.List<?> list = (java.util.List<?>) value;
            return list.isEmpty() ? "Unknown" : String.valueOf(list.get(0));
        }
        return value != null ? String.valueOf(value) : "Unknown";
    }



}
