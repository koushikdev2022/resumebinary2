package rajeev.binary.teams.user.helper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import rajeev.binary.teams.config.annotation.Helper;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Helper
@Slf4j
public class UserHelper {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Value("${urls.baseUrl}")
    private String baseUrl;

    @Async
    public void sendUserInvitationEmail(String email, String workspaceName, String inviteLink) {
        try {
            log.info("Sending invitation email to: {}", email);

            // 1. Fixed Path: Based on your screenshot, the folder is 'templetes' and file is '...Templete.html'
            // If you rename the folder/file to the standard 'templates', update this string.
            String templatePath = "static/templetes/userAccountActiveTemplete.html";
            String htmlContent = readHtmlTemplate(templatePath);

            // 2. Replace placeholders
            htmlContent = htmlContent.replace("{{workspaceName}}", workspaceName != null ? workspaceName : "Your Workspace");
            htmlContent = htmlContent.replace("{{inviteLink}}", inviteLink);
            htmlContent = htmlContent.replace("{{baseUrl}}", baseUrl);
            htmlContent = htmlContent.replace("{{email}}", email);

            // 3. Send the email
            sendEmail(email, "🎉 You're Invited to " + workspaceName, htmlContent);

            log.info("Invitation email sent successfully to: {}", email);
        } catch (MessagingException | IOException e) {
            log.error("Failed to send invitation email to: {}", email, e);
            // Since this is @Async, throwing a RuntimeException won't reach the Controller.
            // It will just be logged by the Async execution handler.
        }
    }

    /**
     * Correct way to read files from ClassPath (works in JAR files)
     */
    private String readHtmlTemplate(String templatePath) throws IOException {
        ClassPathResource resource = new ClassPathResource(templatePath);

        // Use getInputStream() instead of Paths.get(resource.getURI())
        try (InputStream inputStream = resource.getInputStream()) {
            byte[] bytes = inputStream.readAllBytes();
            return new String(bytes, StandardCharsets.UTF_8);
        }
    }

    @Async
    public void sendOtpEmail(String email, String otp) {
        try {
            log.info("Sending OTP email to: {}", email);
            String html = "<div style='font-family:Arial,sans-serif;padding:20px'>"
                    + "<h2>Your OTP Code</h2>"
                    + "<p>Use the following OTP to proceed:</p>"
                    + "<h1 style='letter-spacing:8px;color:#2563eb'>" + otp + "</h1>"
                    + "<p>This OTP is valid for <strong>5 minutes</strong>.</p>"
                    + "<p style='color:#6b7280;font-size:12px'>If you did not request this, please ignore this email.</p>"
                    + "</div>";
            sendEmail(email, "Your OTP Code", html);
            log.info("OTP email sent successfully to: {}", email);
        } catch (MessagingException e) {
            log.error("Failed to send OTP email to: {}", email, e);
        }
    }

    private void sendEmail(String to, String subject, String htmlContent) throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

        helper.setFrom(senderEmail);
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(htmlContent, true); // true indicates HTML content

        mailSender.send(mimeMessage);
    }
}