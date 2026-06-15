package com.example.unveil.Controller;

import com.example.unveil.DTO.ProjectDTO.ProjectRequestDTO;
import com.example.unveil.DTO.ProjectDTO.ProjectResponseDTO;
import com.example.unveil.Service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ProjectController {

    private final ProjectService projectService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<ProjectResponseDTO> addProject(@PathVariable Long userId, @RequestBody ProjectRequestDTO dto) {
        return ResponseEntity.ok(projectService.addProject(userId, dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(projectService.getProjectsByUser(userId));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> updateProject(@PathVariable Long projectId, @RequestBody ProjectRequestDTO dto) {
        return ResponseEntity.ok(projectService.updateProject(projectId, dto));
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.deleteProject(projectId));
    }
}
