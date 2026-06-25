package rajeev.binary.teams.fromsubmit.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.fromsubmit.dto.CandidateDto;
import rajeev.binary.teams.fromsubmit.dto.CandidateSearchDto;
import rajeev.binary.teams.fromsubmit.service.WorkspaceCandidateService;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/candidate/workspace")
@RequiredArgsConstructor
public class WorkspaceCandidateController {

    private final WorkspaceCandidateService workspaceCandidateService;

    @PostMapping("/candidate")
    public ResponseEntity<?> getWorkspaceCandidate(@RequestBody CandidateSearchDto candidateSearchDto, @AuthenticationPrincipal JwtUserDetails userDetails) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long id = userDetails.getId();
            List<CandidateDto> data = workspaceCandidateService.list(candidateSearchDto,id);
            response.put("status", true);
            response.put("message", "saved successfully");
            response.put("data", data);
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/get/workspace/candidate/{workspaceId}")
    public ResponseEntity<?> getWorkspaceCandidate(@AuthenticationPrincipal JwtUserDetails userDetails,@PathVariable(required=false) Long workspaceId) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long id = userDetails.getId();
            WorkspaceDto data = workspaceCandidateService.workspaceCandidateList(workspaceId);
            response.put("status", true);
            response.put("data", data);
            response.put("message", "found successfully");
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
}
