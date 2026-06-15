package com.example.unveil.Service;

import com.example.unveil.DTO.SocialLinkDTO.SocialLinkRequestDTO;
import com.example.unveil.DTO.SocialLinkDTO.SocialLinkResponseDTO;
import com.example.unveil.Entity.SocialLink;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.SocialLinkMapper;
import com.example.unveil.Repository.SocialLinkRepository;
import com.example.unveil.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SocialLinkService {

    private final SocialLinkRepository socialLinkRepository;
    private final UserRepository userRepository;
    private final SocialLinkMapper socialLinkMapper;

    public SocialLinkResponseDTO addSocialLink(Long userId, SocialLinkRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        SocialLink link = socialLinkMapper.toEntity(dto);
        link.setUser(user);
        SocialLink saved = socialLinkRepository.save(link);
        return socialLinkMapper.toResponseDto(saved);
    }

    public List<SocialLinkResponseDTO> getSocialLinksForUser(Long userId) {
        return socialLinkRepository.findByUserId(userId)
                .stream()
                .map(socialLinkMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public Optional<SocialLinkResponseDTO> updateSocialLink(Long id, SocialLinkRequestDTO dto) {
        return socialLinkRepository.findById(id).map(existing -> {
            socialLinkMapper.updateSocialLinkFromDto(dto, existing);
            SocialLink updated = socialLinkRepository.save(existing);
            return socialLinkMapper.toResponseDto(updated);
        });
    }

    public void deleteSocialLink(Long id) {
        socialLinkRepository.deleteById(id);
    }
}
