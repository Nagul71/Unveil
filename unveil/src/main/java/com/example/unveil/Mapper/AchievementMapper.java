package com.example.unveil.Mapper;

import com.example.unveil.DTO.AchievementDTO.AchievementRequestDTO;
import com.example.unveil.DTO.AchievementDTO.AchievementResponseDTO;
import com.example.unveil.Entity.Achievement;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AchievementMapper {

    Achievement toEntity(AchievementRequestDTO dto);

    AchievementResponseDTO toResponseDto(Achievement achievement);

    List<AchievementResponseDTO> toResponseDtos(List<Achievement> achievements);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAchievementFromDto(AchievementRequestDTO dto, @MappingTarget Achievement achievement);
}
