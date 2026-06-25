package rajeev.binary.teams.plan.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.plan.dto.PlanDto;
import rajeev.binary.teams.plan.service.PlanService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plan")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @GetMapping
    public ResponseEntity<?> list() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<PlanDto> data = planService.getAllPlans();
            response.put("status", true);
            response.put("message", "data found");
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        } catch (IllegalStateException e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        } catch (RuntimeException e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
}
