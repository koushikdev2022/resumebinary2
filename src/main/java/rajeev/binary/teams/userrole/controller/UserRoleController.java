package rajeev.binary.teams.userrole.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.userrole.dto.MasterUserRoleDto;
import rajeev.binary.teams.userrole.entity.MasterUserRoleEntity;
import rajeev.binary.teams.userrole.repository.UserRoleRepository;
import rajeev.binary.teams.userrole.service.UserRoleService;
import rajeev.binary.teams.workspace.dto.WorkspaceDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class UserRoleController {
    private final UserRoleService userRoleService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        Map<String, Object> response = new HashMap<>();
        try{
            List<MasterUserRoleDto> data = userRoleService.list();
            response.put("status", true);
            response.put("message", "data found");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        }catch(Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
}
