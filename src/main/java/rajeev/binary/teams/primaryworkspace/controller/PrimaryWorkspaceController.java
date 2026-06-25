package rajeev.binary.teams.primaryworkspace.controller;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.primaryworkspace.dto.PrimaryWorkspaceDto;
import rajeev.binary.teams.primaryworkspace.entity.PrimaryWorkspaceEntity;
import rajeev.binary.teams.primaryworkspace.service.PrimaryWorkspaceService;

import java.security.PrivateKey;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/workspace/primary")
public class PrimaryWorkspaceController {

    private final PrimaryWorkspaceService PrimaryWorkspaceService;


    @PostMapping("/data")
    public ResponseEntity<?> saveAndUpdate(@AuthenticationPrincipal JwtUserDetails jwtUserDetails, @RequestBody PrimaryWorkspaceDto pdto){
        Map<String,Object> response = new HashMap<>();
        try{
            PrimaryWorkspaceService.saveToTheTable(jwtUserDetails.getId(),pdto.getWorkspaceId());
            response.put("status",true);
            response.put("message","data save");
            response.put("statusCode",201);

            return ResponseEntity.status(201).body(response);
        }catch(Exception e){
            response.put("status",false);
            response.put("message",e.getMessage());
            response.put("statusCode",400);
            response.put("error",e.getStackTrace());

            return ResponseEntity.status(400).body(response);
        }

    }

}
