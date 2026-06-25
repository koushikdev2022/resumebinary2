package rajeev.binary.teams.fromImage.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import rajeev.binary.teams.annotation.CheckStorage;
import rajeev.binary.teams.config.JwtUserDetails;
import rajeev.binary.teams.fromImage.service.FormImageService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/form-image")
@RequiredArgsConstructor
public class FormImageController {
    private final FormImageService formImageService;

    @PostMapping("/image")
    @CheckStorage
    public ResponseEntity<?> saveData(@RequestParam("file") MultipartFile file, @AuthenticationPrincipal JwtUserDetails user){
        Map<String,Object> response = new HashMap<>();
        try{
            String userEmail = user.getEmail();
            String filePublicUrl = formImageService.saveFile(file,userEmail);
            response.put("status",true);
            response.put("statusCode",200);
            response.put("message","data save");
            response.put("url",filePublicUrl);
            return ResponseEntity.status(200).body(response);
        }catch(Exception e) {
            response.put("status",false);
            response.put("statusCode",400);
            response.put("message",e.getMessage());
            return ResponseEntity.status(400).body(response);
        }
    }
}
