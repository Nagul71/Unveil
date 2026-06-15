package com.example.unveil.Service;

import com.example.unveil.DTO.EducationDTO.EducationRequestDTO;
import com.example.unveil.DTO.EducationDTO.EducationResponseDTO;
import com.example.unveil.Entity.Education;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.EducationMapper;
import com.example.unveil.Repository.EducationRepository;
import com.example.unveil.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class EducationService{

    private final EducationRepository educationRepository;
    private final UserRepository userRepository;
    private final EducationMapper educationMapper;


    public EducationResponseDTO createEducation(Long userId, EducationRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));

        Education education = educationMapper.toEntity(dto);
        education.setUser(user);

        Education saved = educationRepository.save(education);
        return educationMapper.toResponseDto(saved);
    }


    @Transactional(readOnly = true)
    public List<EducationResponseDTO> getEducationByUser(Long userId) {
        return educationRepository.findByUserIdOrderByStartYearDesc(userId)
                .stream()
                .map(educationMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public Optional<EducationResponseDTO> getEducationById(Long id) {
        return educationRepository.findById(id).map(educationMapper::toResponseDto);
    }


    public EducationResponseDTO updateEducation(Long id, EducationRequestDTO dto) {
        Education education = educationRepository.findById(id).orElseThrow(()->new RuntimeException("Education not found with this ID"+id));
        educationMapper.updateEducationFromDto(dto,education);
        Education saved = educationRepository.save(education);
        return educationMapper.toResponseDto(saved);
    }

    public void deleteEducation(Long id) {
        educationRepository.deleteById(id);
    }
}
