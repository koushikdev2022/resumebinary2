package rajeev.binary.teams.subscription.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.subscription.dto.SubscriptionDto;
import rajeev.binary.teams.subscription.dto.request.CreateSubscriptionRequest;
import rajeev.binary.teams.subscription.dto.request.VerifyPaymentRequest;
import rajeev.binary.teams.subscription.service.SubscriptionService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@Valid @RequestBody CreateSubscriptionRequest request,
                                    BindingResult bindingResult,
                                    @AuthenticationPrincipal JwtUserDetails jwtUser) {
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
        try {
            SubscriptionDto data = subscriptionService.createSubscription(request, jwtUser.getId());
            response.put("status", true);
            response.put("message", "Subscription created");
            response.put("statusCode", 201);
            response.put("data", data);
            return ResponseEntity.status(201).body(response);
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

    @PostMapping("/verify")
    public ResponseEntity<?> verify(@Valid @RequestBody VerifyPaymentRequest request,
                                    BindingResult bindingResult) {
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
        try {
            SubscriptionDto data = subscriptionService.verifyPayment(request);
            response.put("status", true);
            response.put("message", "Payment verified");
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

    @GetMapping("/current")
    public ResponseEntity<?> current(@AuthenticationPrincipal JwtUserDetails jwtUser) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<SubscriptionDto> data = subscriptionService.getCurrentSubscription(jwtUser.getId());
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

    @GetMapping
    public ResponseEntity<?> list(@AuthenticationPrincipal JwtUserDetails jwtUser) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<SubscriptionDto> data = subscriptionService.getAllSubscriptions(jwtUser.getId());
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

    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable Long id,
                                    @AuthenticationPrincipal JwtUserDetails jwtUser) {
        Map<String, Object> response = new HashMap<>();
        try {
            SubscriptionDto data = subscriptionService.cancelSubscription(id, jwtUser.getId());
            response.put("status", true);
            response.put("message", "Subscription cancelled");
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
