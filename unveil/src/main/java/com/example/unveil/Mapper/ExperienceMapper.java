package com.example.unveil.Mapper;

import com.example.unveil.DTO.ExperienceDTO.ExperienceRequestDTO;
import com.example.unveil.DTO.ExperienceDTO.ExperienceResponseDTO;
import com.example.unveil.Entity.Experience;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ExperienceMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.fullName", target = "userName")
    ExperienceResponseDTO toResponseDTO(Experience experience);

    Experience toEntity(ExperienceRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateExperienceFromDto(ExperienceRequestDTO dto, @MappingTarget Experience experience);
}
