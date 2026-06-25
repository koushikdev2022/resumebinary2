package rajeev.binary.teams.form.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import rajeev.binary.teams.form.dto.FormDto;
import rajeev.binary.teams.form.dto.FromImageDataDto;
import rajeev.binary.teams.form.service.FromService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/form")
public class FormController {

    private final FromService fromService;

    @PostMapping("/add/update")
    private ResponseEntity<?> add(@Valid @RequestBody FormDto formDto, BindingResult bindingResult) {
        Map<String,Object> response = new HashMap<>();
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
            String link = fromService.saveUpdate(formDto);
            response.put("status", true);
            response.put("message", "Save or updated");
            response.put("link", link);
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }

    @GetMapping("/get")
    private ResponseEntity<?> getForms(@RequestParam(required = true) Long workspaceid ,@RequestParam(required = false) Long formid,@RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size) {
        Map<String,Object> response = new HashMap<>();
        try{
            Page<FormDto> data = fromService.dataReturn(workspaceid,formid,page, size);
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }

    }

    @GetMapping("/slug")
    private ResponseEntity<?> getForms(@RequestParam(required = true) String slug ) {
        Map<String,Object> response = new HashMap<>();
        try{
            FormDto data = fromService.slug(slug);
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }

    }

    @GetMapping("/edit/{id}")
    private ResponseEntity<?> getFormById(@PathVariable Long id) {
        Map<String,Object> response = new HashMap<>();
        try{
            FormDto data = fromService.getFormById(id);
            if (data == null) {
                response.put("status", false);
                response.put("message", "Form not found");
                response.put("statusCode", 404);
                return ResponseEntity.status(404).body(response);
            }
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("data", data);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }


    @PostMapping("/update-image")
    private ResponseEntity<?> uploadImage(@RequestBody FromImageDataDto fromImageDataDto){
        Map<String,Object> response = new HashMap<>();
        try{
            fromService.updateImage(fromImageDataDto);
            response.put("status", true);
            response.put("statusCode", 200);
            response.put("message", "Image updated successfully");
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 422);
            return ResponseEntity.status(422).body(response);
        }catch (Exception e){
            response.put("status", false);
            response.put("message", e.getMessage());
            response.put("statusCode", 400);
            response.put("error", e.getStackTrace());
            return ResponseEntity.status(400).body(response);
        }
    }
}
