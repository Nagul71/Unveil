package com.example.unveil.DTO.ExperienceDTO;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ExperienceResponseDTO {
    private Long id;
    private String organization;
    private String role;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrent;
    private String logoUrl;
    private Long userId;
    private String userName;
}
