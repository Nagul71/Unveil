package com.example.unveil.Mapper;

import com.example.unveil.DTO.SocialLinkDTO.SocialLinkRequestDTO;
import com.example.unveil.DTO.SocialLinkDTO.SocialLinkResponseDTO;
import com.example.unveil.Entity.SocialLink;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface SocialLinkMapper {

    SocialLinkResponseDTO toResponseDto(SocialLink link);

    SocialLink toEntity(SocialLinkRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateSocialLinkFromDto(SocialLinkRequestDTO dto, @MappingTarget SocialLink link);
}
