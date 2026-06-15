package com.example.unveil.DTO.ProjectDTO;

import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaResponseDTO;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class ProjectResponseDTO {
    private Long id;
    private String title;
    private String category;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String role;
    private String location;
    private String impact;
    private String projectLink;
    private String repoLink;
    private String highlightImageUrl;
    private Integer orderIndex;
    private Boolean visibility;
    private List<ProjectMediaResponseDTO> media;
}
