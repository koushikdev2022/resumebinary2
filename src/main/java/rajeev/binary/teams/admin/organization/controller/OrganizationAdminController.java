package rajeev.binary.teams.admin.organization.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.admin.organization.dto.OrganizationAdminDto;
import rajeev.binary.teams.admin.organization.service.OrganizationAdminService;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api/organizations")
public class OrganizationAdminController {

    private final OrganizationAdminService organizationAdminService;

    @GetMapping("/list")
    public ResponseEntity<?> organization(@RequestParam(value = "page", defaultValue = "1",required = false) int page,
                                          @RequestParam(value = "limit", defaultValue = "10",required = false) int limit){
        Map<String,Object> response = new HashMap<>();
        try{
            Map<String, Object> paginatedData = organizationAdminService.allList(page, limit);
            response.put("status",true);
            response.put("data",paginatedData);
            response.put("statusCode",200);
            response.put("message","data found");

            return ResponseEntity.status(200).body(response);
        } catch (RuntimeException e) {
            response.put("status",false);
            response.put("statusCode",422);
            response.put("message",e.getMessage());

            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status",false);
            response.put("statusCode",400);
            response.put("message",e.getMessage());
            response.put("error",e.getStackTrace());

            return ResponseEntity.status(400).body(response);
        }
    }

    @PatchMapping("/status")
    public ResponseEntity<?> status(@RequestParam(required = true) Long id){
        Map<String,Object> response = new HashMap<>();
        try{
            organizationAdminService.update(id);
            response.put("status",true);
            response.put("statusCode",200);
            response.put("message","update");

            return ResponseEntity.status(200).body(response);
        } catch (RuntimeException e) {
            response.put("status",false);
            response.put("statusCode",422);
            response.put("message",e.getMessage());

            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status",false);
            response.put("statusCode",400);
            response.put("message",e.getMessage());
            response.put("error",e.getStackTrace());

            return ResponseEntity.status(400).body(response);
        }
    }
}
