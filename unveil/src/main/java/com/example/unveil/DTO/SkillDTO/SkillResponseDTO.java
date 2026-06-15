package com.example.unveil.DTO.SkillDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SkillResponseDTO {

    private Long id;
    private String skillName;
    private String category;
    private String proficiency;
    private String description;
    private String iconUrl;
}
