package rajeev.binary.teams.workspace.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;
import rajeev.binary.teams.workspace.entity.WorkspaceEntity;
import rajeev.binary.teams.workspace.service.WorkspaceService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspace")
@RequiredArgsConstructor
public class WorkSpaceController {

    private final WorkspaceService workspaceService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody WorkspaceDto workspacedto, BindingResult bindingResult, @AuthenticationPrincipal JwtUserDetails jwtUser) {
        Map<String, Object> response = new HashMap<>();
        if (bindingResult.hasFieldErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            response.put("status", false);
            response.put("message", "Validation failed");
            response.put("errors", errors);
            return ResponseEntity.status(422).body(response);
        }
        try{
            var create = workspaceService.createWorkspace(workspacedto, jwtUser.getId());
            response.put("status", true);
            response.put("message", "workspace created");
            response.put("statusCode", 201);
            return ResponseEntity.status(201).body(response);
        }catch(IllegalStateException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch(Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
    @GetMapping
    public ResponseEntity<?> list(@AuthenticationPrincipal JwtUserDetails jwtUser) {
        Map<String, Object> response = new HashMap<>();
        try{
            List<WorkspaceDto> data = workspaceService.getAllWorkspaces(jwtUser.getId());
            response.put("status", true);
            response.put("message", "data found");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        }catch(IllegalStateException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch(Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
}
