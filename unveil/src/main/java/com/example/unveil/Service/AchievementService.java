package com.example.unveil.Service;

import com.example.unveil.DTO.AchievementDTO.AchievementRequestDTO;
import com.example.unveil.DTO.AchievementDTO.AchievementResponseDTO;
import com.example.unveil.Entity.Achievement;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.AchievementMapper;
import com.example.unveil.Repository.AchievementRepository;
import com.example.unveil.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final AchievementMapper achievementMapper;
    private final UserRepository userRepository;

    public AchievementService(AchievementRepository achievementRepository,
                              AchievementMapper achievementMapper,
                              UserRepository userRepository) {
        this.achievementRepository = achievementRepository;
        this.achievementMapper = achievementMapper;
        this.userRepository = userRepository;
    }

    public AchievementResponseDTO addAchievement(Long userId, AchievementRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Achievement achievement = achievementMapper.toEntity(dto);
        achievement.setUser(user);
        Achievement saved = achievementRepository.save(achievement);

        return achievementMapper.toResponseDto(saved);
    }

    public List<AchievementResponseDTO> getAchievementsByUserId(Long userId) {
        List<Achievement> achievements = achievementRepository.findByUserId(userId);
        return achievementMapper.toResponseDtos(achievements);
    }

    public AchievementResponseDTO updateAchievement(Long id, AchievementRequestDTO dto) {
        Achievement achievement = achievementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Achievement not found with ID: " + id));

        achievementMapper.updateAchievementFromDto(dto, achievement);
        Achievement saved = achievementRepository.save(achievement);

        return achievementMapper.toResponseDto(saved);
    }

    public String deleteAchievement(Long id) {
        achievementRepository.deleteById(id);
        return "Achievement deleted successfully.";
    }
}
