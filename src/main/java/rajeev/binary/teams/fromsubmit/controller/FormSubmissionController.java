package rajeev.binary.teams.fromsubmit.controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.fromsubmit.dto.RequestCandidateDto;
import rajeev.binary.teams.fromsubmit.service.FormSubmissionService;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/fromsubmission")
@RequiredArgsConstructor
public class FormSubmissionController {

    private final FormSubmissionService formSubmissionService;

    @PostMapping("/save")
    public ResponseEntity<?> submitForm(@Valid @RequestBody RequestCandidateDto requestCandidateDto, BindingResult bindingResult) {
        Map<String, Object> response = new HashMap<>();
        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError fieldError : bindingResult.getFieldErrors()) {
                 errors.put(fieldError.getField(), fieldError.getDefaultMessage());
            }
            response.put("status", false);
            response.put("message", "Validation failed");
            response.put("errors", errors);
            return ResponseEntity.status(422).body(response);
        }
        try{
            Map<String,Object> data = formSubmissionService.saveAns(requestCandidateDto);
            response.put("status", true);
            response.put("message", "saved successfully");
            response.put("result", data);
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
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
    public ResponseEntity<?> VideoUpload(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        try{
            response.put("status", true);
            response.put("message", "video uploaded");
            response.put("statusCode", 200);
            return ResponseEntity.status(200).body(response);
        }catch(RuntimeException e){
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

    @PostMapping("/upload/video")
    public ResponseEntity<?> uploadVideo(HttpServletRequest request, @RequestParam("fileName") String fileName,@RequestParam(required = true) Long submissionId,@RequestParam(required = true) Long fieldId,@RequestParam(required = true) String email,@RequestParam(required = true) Long formId)  {
        Map<String, Object> response = new HashMap<>();
        try {
            // We pass the RAW InputStream to the service
            String savedName = formSubmissionService.storeVideo(request.getInputStream(), fileName,submissionId,fieldId,email,formId);

            response.put("status", true);
            response.put("fileName", savedName);
            response.put("statusCode", 200);
            return ResponseEntity.ok(response);

        }catch(IOException e){
            response.put("status", false);
            response.put("message", "Upload failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", "Upload failed: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping("/upload/image")
    public ResponseEntity<?> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam("submissionId") Long submissionId,
            @RequestParam("fieldId") Long fieldId,@RequestParam(required = true) String email,@RequestParam(required = true) Long formId) {

        Map<String, Object> response = new HashMap<>();
        try {
            // "images" is the folder type, we pass the file stream
            String savedPath = formSubmissionService.storeMedia(
                    file.getInputStream(),
                    file.getOriginalFilename(),
                    submissionId,
                    fieldId,
                    "images",
                    email,
                    formId
            );

            response.put("status", true);
            response.put("url", savedPath);
            response.put("statusCode", 200);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", false);
            response.put("message", e.getMessage());
            return ResponseEntity.status(400).body(response);
        }


    }
}
