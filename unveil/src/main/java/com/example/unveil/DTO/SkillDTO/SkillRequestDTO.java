package com.example.unveil.DTO.SkillDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SkillRequestDTO {

    private String skillName;
    private String category;
    private String proficiency;
    private String description;
    private String iconUrl;
}
