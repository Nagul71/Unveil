package com.example.unveil.Controller;

import com.example.unveil.DTO.EducationDTO.EducationRequestDTO;
import com.example.unveil.DTO.EducationDTO.EducationResponseDTO;
import com.example.unveil.Service.EducationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EducationController {

    private final EducationService educationService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<EducationResponseDTO> createEducation(
            @PathVariable Long userId,
            @Validated @RequestBody EducationRequestDTO dto) {

        EducationResponseDTO responseDTO = educationService.createEducation(userId, dto);
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<EducationResponseDTO>> getEducationByUser(@PathVariable Long userId) {
        List<EducationResponseDTO> list = educationService.getEducationByUser(userId);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EducationResponseDTO> getById(@PathVariable Long id) {
        return educationService.getEducationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EducationResponseDTO> updateEducation(
            @PathVariable Long id,
            @Validated @RequestBody EducationRequestDTO dto) {

        EducationResponseDTO education = educationService.updateEducation(id, dto);
        return ResponseEntity.ok(education);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEducation(@PathVariable Long id) {
        educationService.deleteEducation(id);
        return ResponseEntity.noContent().build();
    }
}
