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
import rajeev.binary.teams.organization.dto.login.LoginDto;
import rajeev.binary.teams.organization.dto.otp.OtpDto;
import rajeev.binary.teams.organization.dto.otp.VerifyOtpDto;
import rajeev.binary.teams.user.dto.loginuserdto.LoginUserDto;
import rajeev.binary.teams.user.service.UserUrlService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/userurl")
public class UserLoginController {
    private final UserUrlService userUrlService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginUserDto loginDto, BindingResult bindingResult) {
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
            var data = userUrlService.login(loginDto);
            response.put("status", true);
            response.put("message", "login successfull");
            response.put("statusCode", 200);
            response.put("id", data.getId());
            response.put("otp", data.getOtp());
            return ResponseEntity.status(200).body(response);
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

    @PostMapping("/resent/otp")
    public ResponseEntity<?> generateOtp(@Valid @RequestBody OtpDto otpDto, BindingResult bindingResult) {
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
            var data = userUrlService.resend(otpDto);
            response.put("status", true);
            response.put("message", "otp generated");
            response.put("otp", data.getOtp());
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        } catch (RuntimeException e) {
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

    @PostMapping("/verfy/otp")
    public ResponseEntity<?> verifyOtp(@Valid @RequestBody VerifyOtpDto verifyOtpDto, BindingResult bindingResult) {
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
            var data = userUrlService.verify(verifyOtpDto);
            data.setPassword(null);
            var token = userUrlService.token(data);
            response.put("status", true);
            response.put("message", "otp generated");
            response.put("statusCode", 200);
            response.put("data", data);
            response.put("token", token);
            return ResponseEntity.status(200).body(response);
        } catch (RuntimeException e) {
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
