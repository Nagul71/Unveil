package com.example.unveil.Mapper;

import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaRequestDTO;
import com.example.unveil.DTO.ProjectMediaDTO.ProjectMediaResponseDTO;
import com.example.unveil.Entity.ProjectMedia;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ProjectMediaMapper {

    ProjectMediaResponseDTO toResponseDTO(ProjectMedia media);

    ProjectMedia toEntity(ProjectMediaRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProjectMediaFromDto(ProjectMediaRequestDTO dto, @MappingTarget ProjectMedia existing);
}
