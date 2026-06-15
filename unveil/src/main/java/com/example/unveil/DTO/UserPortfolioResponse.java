package com.example.unveil.DTO;
import com.example.unveil.Entity.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data
@AllArgsConstructor
public class UserPortfolioResponse {
    private User user;
    private List<Skill> skills;
    private List<Project> projects;
    private List<Experience> experiences;
    private List<Education> education;
    private List<Achievement> achievements;
    private List<SocialLink> socialLinks;
}
