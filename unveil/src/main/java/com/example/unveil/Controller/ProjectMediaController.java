package com.example.unveil.Controller;

import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaRequestDTO;
import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaResponseDTO;
import com.example.unveil.Service.ProjectMediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project-media")
@RequiredArgsConstructor
public class ProjectMediaController {

    private final ProjectMediaService projectMediaService;

    @PostMapping("/project/{projectId}")
    public ResponseEntity<ProjectMediaResponseDTO> addMedia(
            @PathVariable Long projectId,
            @RequestBody ProjectMediaRequestDTO dto) {
        return ResponseEntity.ok(projectMediaService.addMedia(projectId, dto));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectMediaResponseDTO>> getMediaByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectMediaService.getMediaByProject(projectId));
    }

    @PutMapping("/{mediaId}")
    public ResponseEntity<ProjectMediaResponseDTO> updateMedia(
            @PathVariable Long mediaId,
            @RequestBody ProjectMediaRequestDTO dto) {
        return projectMediaService.updateMedia(mediaId, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{mediaId}")
    public ResponseEntity<String> deleteMedia(@PathVariable Long mediaId) {
        projectMediaService.deleteMedia(mediaId);
        return ResponseEntity.ok("Project media deleted successfully.");
    }
}
