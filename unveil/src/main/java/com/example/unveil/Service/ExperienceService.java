package com.example.unveil.Service;

import com.example.unveil.DTO.ExperienceDTO.ExperienceRequestDTO;
import com.example.unveil.DTO.ExperienceDTO.ExperienceResponseDTO;
import com.example.unveil.Entity.Experience;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.ExperienceMapper;
import com.example.unveil.Repository.ExperienceRepository;
import com.example.unveil.Repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExperienceService {

    private final ExperienceRepository experienceRepository;
    private final UserRepository userRepository;
    private final ExperienceMapper experienceMapper;

    public ExperienceService(ExperienceRepository experienceRepository, UserRepository userRepository, ExperienceMapper experienceMapper) {
        this.experienceRepository = experienceRepository;
        this.userRepository = userRepository;
        this.experienceMapper = experienceMapper;
    }

    public ExperienceResponseDTO addExperience(Long userId, ExperienceRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        Experience experience = experienceMapper.toEntity(dto);
        experience.setUser(user);
        Experience saved = experienceRepository.save(experience);
        return experienceMapper.toResponseDTO(saved);
    }

    public List<ExperienceResponseDTO> getExperiencesByUserId(Long userId) {
        return experienceRepository.findByUserId(userId)
                .stream()
                .map(experienceMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public ExperienceResponseDTO updateExperience(Long id, ExperienceRequestDTO dto) {
        Experience existing = experienceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Experience not found with ID: " + id));
        experienceMapper.updateExperienceFromDto(dto, existing);
        Experience saved = experienceRepository.save(existing);
        return experienceMapper.toResponseDTO(saved);
    }

    public String deleteExperience(Long id) {
        experienceRepository.deleteById(id);
        return "Experience deleted successfully";
    }
}
