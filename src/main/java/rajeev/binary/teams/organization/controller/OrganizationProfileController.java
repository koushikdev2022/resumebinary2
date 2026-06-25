package rajeev.binary.teams.organization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.organization.dto.OrganizationProfileDto;
import rajeev.binary.teams.organization.service.OrganizationProfileService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user/organization/profile")
@RequiredArgsConstructor
public class OrganizationProfileController {

    private final OrganizationProfileService organizationProfileService;

    @GetMapping
    public ResponseEntity<?> getProfile(@AuthenticationPrincipal JwtUserDetails jwtUserDetails) {
        Map<String, Object> response = new HashMap<>();
        try {
            var data = organizationProfileService.getProfile(jwtUserDetails.getId());
            response.put("status", true);
            response.put("message", "Profile fetched successfully");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            return ResponseEntity.status(400).body(response);
        }
    }

    @PutMapping
    public ResponseEntity<?> updateProfile(
            @AuthenticationPrincipal JwtUserDetails jwtUserDetails,
            @RequestBody OrganizationProfileDto profileDto) {
        Map<String, Object> response = new HashMap<>();
        try {
            var data = organizationProfileService.updateProfile(jwtUserDetails.getId(), profileDto);
            response.put("status", true);
            response.put("message", "Profile updated successfully");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            return ResponseEntity.status(400).body(response);
        }
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadAvatar(
            @AuthenticationPrincipal JwtUserDetails jwtUserDetails,
            @RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        try {
            var data = organizationProfileService.uploadAvatar(jwtUserDetails.getId(), file);
            response.put("status", true);
            response.put("message", "Avatar uploaded successfully");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            return ResponseEntity.status(400).body(response);
        }
    }
}