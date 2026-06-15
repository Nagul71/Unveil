package com.example.unveil.DTO.AchievementDTO;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AchievementResponseDTO {
    private Long id;
    private String title;
    private String issuer;
    private LocalDate date;
    private String description;
    private String imageUrl;
    private String highlightColor;
}
