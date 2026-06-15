package com.example.unveil.DTO.SocialLinkDTO;

import lombok.Data;

@Data
public class SocialLinkResponseDTO {
    private Long id;
    private String platform;
    private String url;
    private String iconUrl;
}
