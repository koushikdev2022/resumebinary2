package rajeev.binary.teams.user.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.user.dto.activate.ActivateUserDto;
import rajeev.binary.teams.user.service.UserService;

import java.util.Base64;
import java.nio.charset.StandardCharsets;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class UserProfileViewController {

    private final UserService userService;

    @GetMapping("/activate")
    public String showActivationForm(@RequestParam String token, Model model) {
        try {
            byte[] decodedBytes = Base64.getUrlDecoder().decode(token);
            String email = new String(decodedBytes, StandardCharsets.UTF_8);

            model.addAttribute("email", email);
            model.addAttribute("token", token);
            model.addAttribute("activateDto", new ActivateUserDto());

            // Because of the 'prefix' in application.properties,
            // this now looks in: src/main/resources/static/templetes/activationForm.html
            return "activationForm";
        } catch (Exception e) {
            // Looks for src/main/resources/static/templetes/error.html
            return "error";
        }
    }

    @PostMapping("/activate")
    public String processActivation(@Valid @ModelAttribute("activateDto") ActivateUserDto activateDto,
                                    BindingResult bindingResult,
                                    Model model) {
        if (bindingResult.hasErrors()) {
            // Validation failed (e.g., password doesn't match the pattern)
            model.addAttribute("email", activateDto.getEmail());
            // No need to manually add errors; Thymeleaf's #fields handles it
            return "activationForm";
        }

        try {
            userService.activateUserAccount(activateDto);
            return "activationSuccess";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("email", activateDto.getEmail());
            return "activationForm";
        }
    }
}