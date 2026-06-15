package com.example.unveil.DTO.ExperienceDTO;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ExperienceRequestDTO {
    private String organization;
    private String role;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isCurrent;
    private String logoUrl;
}
