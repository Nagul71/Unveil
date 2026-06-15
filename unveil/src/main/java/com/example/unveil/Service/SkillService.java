package com.example.unveil.Service;
import com.example.unveil.DTO.SkillDTO.SkillRequestDTO;
import com.example.unveil.DTO.SkillDTO.SkillResponseDTO;
import com.example.unveil.Entity.Skill;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.SkillMapper;
import com.example.unveil.Repository.SkillRepository;
import com.example.unveil.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    private final UserRepository userRepository;
    private final SkillMapper skillMapper;
    private final SkillRepository skillRepository;

    public SkillService(UserRepository userRepository, SkillMapper skillMapper, SkillRepository skillRepository)
    {
        this.userRepository = userRepository;
        this.skillMapper = skillMapper;
        this.skillRepository = skillRepository;
    }


    public SkillResponseDTO adduser(Long userId, SkillRequestDTO dto) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));
        Skill skill = skillMapper.skillToEntity(dto);
        skill.setUser(user);
        Skill saved = skillRepository.save(skill);
        return skillMapper.toResponseDTO(saved);
    }

    public List<SkillResponseDTO> getSkillByUserId(Long userId) {
        List<Skill> skill = skillRepository.findByUserId(userId);
        return skillMapper.toResponseDTOs(skill);
    }

    public String deleteSkillById(Long skillId) {
        skillRepository.deleteById(skillId);
        return "DELTED SUCCESSFULLY";
    }

    public SkillResponseDTO updateSkillById(Long skillId, SkillRequestDTO dto) {
        Skill skill = skillRepository.findById(skillId).orElseThrow(() -> new RuntimeException("Skill not found with ID: " + skillId));;

        skillMapper.updateSkillFromDto(dto,skill);

        Skill saved = skillRepository.save(skill);

        return skillMapper.toResponseDTO(saved);

    }
}
