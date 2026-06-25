package rajeev.binary.teams.admin.plan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.admin.plan.dto.PlanAdminAccessDto;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;
import rajeev.binary.teams.admin.plan.service.PlanAdminService;
import rajeev.binary.teams.plan.repository.PlanRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api/plan")
public class PlanAdminController {
    private final PlanAdminService planAdminService;
    @GetMapping("/list")
    public ResponseEntity<?> plan(){
        Map<String,Object> response = new HashMap<>();
        try{
            List<PlanAdminDto> plan = planAdminService.plan();
            response.put("status",true);
            response.put("statusCode",200);
            response.put("data",plan);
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
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePlan(@PathVariable Long id, @RequestBody PlanAdminDto planAdminDto) {
        Map<String, Object> response = new HashMap<>();
        try {
            PlanAdminDto updatedPlan = planAdminService.updatePlan(id, planAdminDto);
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("data", updatedPlan);
            response.put("message", "Plan updated successfully");
            return ResponseEntity.status(200).body(response);
        } catch (Exception e) {
            return buildErrorResponse(e);
        }
    }

    // 2. API for updating plan access controls
    @PutMapping("/access/update/{id}")
    public ResponseEntity<?> updatePlanAccess(@PathVariable Long id, @RequestBody PlanAdminAccessDto planAdminAccessDto) {
        Map<String, Object> response = new HashMap<>();
        try {
            PlanAdminAccessDto updatedAccess = planAdminService.updatePlanAccess(id, planAdminAccessDto);
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("data", updatedAccess);
            response.put("message", "Plan access properties updated successfully");
            return ResponseEntity.status(200).body(response);
        } catch (Exception e) {
            return buildErrorResponse(e);
        }
    }

    private ResponseEntity<?> buildErrorResponse(Exception e) {
        Map<String, Object> response = new HashMap<>();
        boolean isRuntime = e instanceof RuntimeException;
        response.put("status", false);
        response.put("statusCode", isRuntime ? 422 : 400);
        response.put("message", e.getMessage());
        if (!isRuntime) {
            response.put("error", e.getStackTrace());
        }
        return ResponseEntity.status(isRuntime ? 422 : 400).body(response);
    }

}
