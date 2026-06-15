package com.example.unveil.DTO.ProjectMediaDTO;

import lombok.Data;

@Data
public class ProjectMediaRequestDTO {
    private String mediaUrl;
    private String mediaType;  // image / video / doc / audio
    private String caption;
    private Integer displayOrder;
}
