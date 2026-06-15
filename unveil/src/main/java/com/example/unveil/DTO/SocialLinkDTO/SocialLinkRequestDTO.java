package com.example.unveil.DTO.SocialLinkDTO;

import lombok.Data;

@Data
public class SocialLinkRequestDTO {
    private String platform; // e.g. LinkedIn, Instagram
    private String url;
    private String iconUrl;
}
