package com.example.unveil.Mapper;

import com.example.unveil.DTO.EducationDTO.EducationRequestDTO;
import com.example.unveil.DTO.EducationDTO.EducationResponseDTO;
import com.example.unveil.Entity.Education;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EducationMapper {

    // Entity → ResponseDTO
    @Mappings({
            @Mapping(source = "id", target = "id"),
            @Mapping(source = "institution", target = "institution"),
            @Mapping(source = "degreeOrCourse", target = "degreeOrCourse"),
            @Mapping(source = "field", target = "field"),
            @Mapping(source = "startYear", target = "startYear"),
            @Mapping(source = "endYear", target = "endYear"),
            @Mapping(source = "description", target = "description"),
            @Mapping(source = "certificateUrl", target = "certificateUrl"),
    })
    EducationResponseDTO toResponseDto(Education education);

    // RequestDTO → Entity
    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(source = "institution", target = "institution"),
            @Mapping(source = "degreeOrCourse", target = "degreeOrCourse"),
            @Mapping(source = "field", target = "field"),
            @Mapping(source = "startYear", target = "startYear"),
            @Mapping(source = "endYear", target = "endYear"),
            @Mapping(source = "description", target = "description"),
            @Mapping(source = "certificateUrl", target = "certificateUrl"),
            @Mapping(target = "user", ignore = true) // set user in service
    })
    Education toEntity(EducationRequestDTO dto);

    // Partial update (PATCH)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEducationFromDto(EducationRequestDTO dto, @MappingTarget Education education);
}
