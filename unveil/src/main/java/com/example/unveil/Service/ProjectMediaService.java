package com.example.unveil.Service;

import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaRequestDTO;
import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaResponseDTO;
import com.example.unveil.Entity.Project;
import com.example.unveil.Entity.ProjectMedia;
import com.example.unveil.Mapper.ProjectMediaMapper;
import com.example.unveil.Repository.ProjectMediaRepository;
import com.example.unveil.Repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectMediaService {

    private final ProjectMediaRepository projectMediaRepository;
    private final ProjectRepository projectRepository;
    private final ProjectMediaMapper projectMediaMapper;

    public ProjectMediaResponseDTO addMedia(Long projectId, ProjectMediaRequestDTO dto) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + projectId));

        ProjectMedia media = projectMediaMapper.toEntity(dto);
        media.setProject(project);
        ProjectMedia saved = projectMediaRepository.save(media);
        return projectMediaMapper.toResponseDTO(saved);

    }

    public List<ProjectMediaResponseDTO> getMediaByProject(Long projectId) {
        return projectMediaRepository.findByProjectId(projectId)
                .stream()
                .map(projectMediaMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProjectMediaResponseDTO> updateMedia(Long mediaId, ProjectMediaRequestDTO dto) {
        return projectMediaRepository.findById(mediaId).map(existing -> {
            projectMediaMapper.updateProjectMediaFromDto(dto, existing);
            ProjectMedia updated = projectMediaRepository.save(existing);
            return projectMediaMapper.toResponseDTO(updated);
        });
    }

    public void deleteMedia(Long mediaId) {
        projectMediaRepository.deleteById(mediaId);
    }
}
