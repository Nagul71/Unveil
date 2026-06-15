package com.example.unveil.Mapper;

import com.example.unveil.DTO.ContactMessageDTO.ContactMessageRequestDTO;
import com.example.unveil.DTO.ContactMessageDTO.ContactMessageResponseDTO;
import com.example.unveil.Entity.ContactMessage;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ContactMessageMapper {

    ContactMessageResponseDTO toResponseDto(ContactMessage contactMessage);

    ContactMessage toEntity(ContactMessageRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateContactMessageFromDto(ContactMessageRequestDTO dto, @MappingTarget ContactMessage message);
}
