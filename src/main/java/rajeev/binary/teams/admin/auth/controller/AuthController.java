package rajeev.binary.teams.admin.auth.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.admin.auth.dto.LoginDto;
import rajeev.binary.teams.admin.auth.dto.LoginResponseDto;
import rajeev.binary.teams.admin.auth.service.AuthService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto loginDto, BindingResult bindingResult){
            Map<String,Object> response = new HashMap<>();
            if (bindingResult.hasErrors()) {
                Map<String, String> errors = new HashMap<>();

                for (FieldError fieldError : bindingResult.getFieldErrors()) {
                    errors.put(fieldError.getField(), fieldError.getDefaultMessage());
                }
                response.put("status", false);
                response.put("statusCode", 422);
                response.put("message", "Validation failed");
                response.put("errors", errors);

                return ResponseEntity.unprocessableEntity().body(response);
            }
            try{
                LoginResponseDto data = authService.login(loginDto);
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
