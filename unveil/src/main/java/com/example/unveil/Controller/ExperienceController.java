package com.example.unveil.Controller;

import com.example.unveil.DTO.ExperienceDTO.ExperienceRequestDTO;
import com.example.unveil.DTO.ExperienceDTO.ExperienceResponseDTO;
import com.example.unveil.Service.ExperienceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
public class ExperienceController {

    private final ExperienceService experienceService;

    public ExperienceController(ExperienceService experienceService) {
        this.experienceService = experienceService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<ExperienceResponseDTO> addExperience(@PathVariable Long userId, @RequestBody ExperienceRequestDTO dto) {
        return ResponseEntity.ok(experienceService.addExperience(userId, dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExperienceResponseDTO>> getExperienceByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(experienceService.getExperiencesByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExperienceResponseDTO> updateExperience(@PathVariable Long id, @RequestBody ExperienceRequestDTO dto) {
        return ResponseEntity.ok(experienceService.updateExperience(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExperience(@PathVariable Long id) {
        return ResponseEntity.ok(experienceService.deleteExperience(id));
    }
}
