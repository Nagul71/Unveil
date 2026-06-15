package com.example.unveil.Controller;

import com.example.unveil.DTO.AchievementDTO.AchievementRequestDTO;
import com.example.unveil.DTO.AchievementDTO.AchievementResponseDTO;
import com.example.unveil.Service.AchievementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@CrossOrigin("http://localhost:5173/")
public class AchievementController {

    private final AchievementService achievementService;

    public AchievementController(AchievementService achievementService) {
        this.achievementService = achievementService;
    }

    @PostMapping("/user/{userId}")
    public ResponseEntity<AchievementResponseDTO> addAchievement(
            @PathVariable Long userId, @RequestBody AchievementRequestDTO dto) {
        return ResponseEntity.ok(achievementService.addAchievement(userId, dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AchievementResponseDTO>> getAchievementsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(achievementService.getAchievementsByUserId(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AchievementResponseDTO> updateAchievement(
            @PathVariable Long id, @RequestBody AchievementRequestDTO dto) {
        return ResponseEntity.ok(achievementService.updateAchievement(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAchievement(@PathVariable Long id) {
        return ResponseEntity.ok(achievementService.deleteAchievement(id));
    }
}
