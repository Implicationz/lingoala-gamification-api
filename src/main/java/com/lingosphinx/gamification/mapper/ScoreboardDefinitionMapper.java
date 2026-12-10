package com.lingosphinx.gamification.mapper;

import com.lingosphinx.gamification.domain.ScoreDefinition;
import com.lingosphinx.gamification.domain.ScoreboardDefinition;
import com.lingosphinx.gamification.dto.ScoreDefinitionDto;
import com.lingosphinx.gamification.dto.ScoreboardDefinitionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScoreboardDefinitionMapper {

    ScoreboardDefinitionDto toDto(ScoreboardDefinition entity);
    ScoreboardDefinition toEntity(ScoreboardDefinitionDto dto);

    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinitionDto toDto(ScoreDefinition entity);
    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinition toEntity(ScoreDefinitionDto dto);

    @Mapping(target = "goalZone", ignore = true)
    @Mapping(target = "scoreDefinitions", ignore = true)
    void updateEntityFromDto(ScoreboardDefinitionDto dto, @MappingTarget ScoreboardDefinition existingScoreboardDefinition);
}
