package com.example.unveil.DTO.ProjectMediaDTO;

import lombok.Data;

@Data
public class ProjectMediaResponseDTO {
    private Long id;
    private String mediaUrl;
    private String mediaType;
    private String caption;
    private Integer displayOrder;
}
