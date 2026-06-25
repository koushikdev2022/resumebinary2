package rajeev.binary.teams.form.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rajeev.binary.teams.form.dto.FormFieldTypeDto;
import rajeev.binary.teams.form.service.FormFieldTypeService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/form")
@RequiredArgsConstructor
public class FormFieldTypeController {

    private final FormFieldTypeService formFieldTypeService;

    /**
     * GET /api/v1/form-field-types
     * Retrieves a list of all form field types (both active and inactive).
     */
    @GetMapping("/type-list")
    public ResponseEntity<Map<String, Object>> getAllFormFieldTypes() {
    List<FormFieldTypeDto> formFieldTypes = formFieldTypeService.getAllFormFieldTypes();
    
    return ResponseEntity.status(200).body(
        Map.of(
            "statusCode", 200,
            "data", formFieldTypes
        )
    );
}

    /**
     * GET /api/v1/form-field-types/active
     * Retrieves a list of only the active form field types.
     * Useful for populating dropdowns on the frontend.
     */
    @GetMapping("/active")
    public ResponseEntity<List<FormFieldTypeDto>> getActiveFormFieldTypes() {
        List<FormFieldTypeDto> activeFormFieldTypes = formFieldTypeService.getActiveFormFieldTypes();
        return ResponseEntity.ok(activeFormFieldTypes);
    }
}
