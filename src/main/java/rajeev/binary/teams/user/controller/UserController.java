package rajeev.binary.teams.user.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.user.dto.adduser.AddUserDto;
import rajeev.binary.teams.user.dto.otp.SendOtpDto;
import rajeev.binary.teams.user.service.UserService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
        private final UserService userService;

        @PostMapping("/add")
        public ResponseEntity<?> addUser(@Valid  @RequestBody AddUserDto addUserDto, BindingResult bindingResult) {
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
                String message = userService.addUser(addUserDto);
                response.put("status", true);
                response.put("message", message);
                response.put("statusCode", 201);
                return ResponseEntity.status(201).body(response);
            }catch (RuntimeException e) {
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

        @PostMapping("/send-otp")
        public ResponseEntity<?> sendOtp(@Valid @RequestBody SendOtpDto sendOtpDto, BindingResult bindingResult) {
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
                var result = userService.sendOtp(sendOtpDto);
                response.put("status", true);
                response.put("message", result.get("message"));
                response.put("otp", result.get("otp"));
                response.put("statusCode", 200);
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
