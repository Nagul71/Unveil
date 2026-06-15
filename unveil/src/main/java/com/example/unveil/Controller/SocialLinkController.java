package com.example.unveil.Controller;

import com.example.unveil.DTO.SocialLinkDTO.SocialLinkRequestDTO;
import com.example.unveil.DTO.SocialLinkDTO.SocialLinkResponseDTO;
import com.example.unveil.Service.SocialLinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/social-links")
@RequiredArgsConstructor
public class SocialLinkController {

    private final SocialLinkService socialLinkService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<SocialLinkResponseDTO> addSocialLink(
            @PathVariable Long userId,
            @RequestBody SocialLinkRequestDTO dto) {
        return ResponseEntity.ok(socialLinkService.addSocialLink(userId, dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SocialLinkResponseDTO>> getSocialLinksForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(socialLinkService.getSocialLinksForUser(userId));
    }

    @PutMapping("/{linkId}")
    public ResponseEntity<SocialLinkResponseDTO> updateSocialLink(
            @PathVariable Long linkId,
            @RequestBody SocialLinkRequestDTO dto) {
        return socialLinkService.updateSocialLink(linkId, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{linkId}")
    public ResponseEntity<String> deleteSocialLink(@PathVariable Long linkId) {
        socialLinkService.deleteSocialLink(linkId);
        return ResponseEntity.ok("Social link deleted successfully.");
    }
}
