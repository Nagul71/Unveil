package com.example.unveil.Mapper;


import com.example.unveil.DTO.SkillDTO.SkillRequestDTO;
import com.example.unveil.DTO.SkillDTO.SkillResponseDTO;
import com.example.unveil.Entity.Skill;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SkillMapper {


    @Mappings({
            @Mapping(source = "skillName", target = "skillName"),
            @Mapping(source = "category", target = "category"),
            @Mapping(source = "proficiency", target = "proficiency"),
            @Mapping(source = "description", target = "description"),
            @Mapping(source = "iconUrl", target = "iconUrl")
    })
    Skill skillToEntity(SkillRequestDTO dto);

    SkillResponseDTO toResponseDTO(Skill skill);
    List<SkillResponseDTO> toResponseDTOs(List<Skill> skills);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateSkillFromDto(SkillRequestDTO dto, @MappingTarget Skill skill);
}
