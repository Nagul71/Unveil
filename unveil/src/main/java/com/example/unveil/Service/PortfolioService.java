package com.example.unveil.Service;

import com.example.unveil.DTO.UserPortfolioResponse;
import com.example.unveil.Entity.*;
import com.example.unveil.Repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PortfolioService {

    private final UserRepository userRepository;
    private final SkillRepository skillRepository;
    private final ProjectRepository projectRepository;
    private final ExperienceRepository experienceRepository;
    private final EducationRepository educationRepository;
    private final AchievementRepository achievementRepository;
    private final SocialLinkRepository socialLinkRepository;

    public PortfolioService(UserRepository userRepository,
                            SkillRepository skillRepository,
                            ProjectRepository projectRepository,
                            ExperienceRepository experienceRepository,
                            EducationRepository educationRepository,
                            AchievementRepository achievementRepository,
                            SocialLinkRepository socialLinkRepository) {
        this.userRepository = userRepository;
        this.skillRepository = skillRepository;
        this.projectRepository = projectRepository;
        this.experienceRepository = experienceRepository;
        this.educationRepository = educationRepository;
        this.achievementRepository = achievementRepository;
        this.socialLinkRepository = socialLinkRepository;
    }

    public UserPortfolioResponse getPortfolio(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        List<Skill> skills = skillRepository.findByUserId(userId);
        List<Project> projects = projectRepository.findByUserId(userId);
        List<Experience> experiences = experienceRepository.findByUserId(userId);
        List<Education> education = educationRepository.findByUserId(userId);
        List<Achievement> achievements = achievementRepository.findByUserId(userId);
        List<SocialLink> socialLinks = socialLinkRepository.findByUserId(userId);

        return new UserPortfolioResponse(user, skills, projects, experiences, education, achievements, socialLinks);
    }
}
