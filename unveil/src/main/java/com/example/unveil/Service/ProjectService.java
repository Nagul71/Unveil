package com.example.unveil.Service;

import com.example.unveil.DTO.ProjectDTO.ProjectRequestDTO;
import com.example.unveil.DTO.ProjectDTO.ProjectResponseDTO;
import com.example.unveil.Entity.Project;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.ProjectMapper;
import com.example.unveil.Repository.ProjectRepository;
import com.example.unveil.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectResponseDTO addProject(Long userId, ProjectRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Project project = projectMapper.toEntity(dto);
        project.setUser(user);

        if (project.getMedia() != null) {
            project.getMedia().forEach(media -> media.setProject(project));
        }

        Project saved = projectRepository.save(project);
        return projectMapper.toResponseDTO(saved);
    }

    public List<ProjectResponseDTO> getProjectsByUser(Long userId) {
        List<Project> projects = projectRepository.findByUserId(userId);
        return projects.stream().map(projectMapper::toResponseDTO).toList();
    }

    public ProjectResponseDTO updateProject(Long projectId, ProjectRequestDTO dto) {
        Project existing = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + projectId));

        projectMapper.updateProjectFromDto(dto, existing);
        Project updated = projectRepository.save(existing);
        return projectMapper.toResponseDTO(updated);
    }

    public String deleteProject(Long id) {
        projectRepository.deleteById(id);
        return "Project deleted successfully.";
    }
}
