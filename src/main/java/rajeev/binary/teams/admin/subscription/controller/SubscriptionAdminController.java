package rajeev.binary.teams.admin.subscription.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.admin.plan.dto.PlanAdminDto;
import rajeev.binary.teams.admin.subscription.dto.SubscriptionAdminDto;
import rajeev.binary.teams.admin.subscription.service.SubscriptionAdminService;
import rajeev.binary.teams.subscription.repository.SubscriptionRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api/subscription")
public class SubscriptionAdminController {

    public final SubscriptionAdminService subscriptionAdminService;

    @GetMapping("/list")
    public ResponseEntity<?> subscription(@RequestParam(required = true) Long id){
        Map<String,Object> response = new HashMap<>();
        try{

            List<SubscriptionAdminDto> data = subscriptionAdminService.findSubscription(id);
            response.put("status",true);
            response.put("statusCode",200);
            response.put("data",data);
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
}
