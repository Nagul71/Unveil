package com.example.unveil.Mapper;

import com.example.unveil.DTO.ProjectDTO.ProjectRequestDTO;
import com.example.unveil.DTO.ProjectDTO.ProjectResponseDTO;
import com.example.unveil.Entity.Project;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = { ProjectMediaMapper.class })
public interface ProjectMapper {

    ProjectResponseDTO toResponseDTO(Project project);

    Project toEntity(ProjectRequestDTO dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateProjectFromDto(ProjectRequestDTO dto, @MappingTarget Project project);
}
