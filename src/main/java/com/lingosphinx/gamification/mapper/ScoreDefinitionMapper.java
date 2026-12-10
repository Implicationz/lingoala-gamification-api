package com.lingosphinx.gamification.mapper;

import com.lingosphinx.gamification.domain.ScoreDefinition;
import com.lingosphinx.gamification.domain.Scoreboard;
import com.lingosphinx.gamification.domain.ScoreboardDefinition;
import com.lingosphinx.gamification.dto.ScoreDefinitionDto;
import com.lingosphinx.gamification.dto.ScoreboardDefinitionDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScoreDefinitionMapper {

    ScoreDefinitionDto toDto(ScoreDefinition entity);
    ScoreDefinition toEntity(ScoreDefinitionDto dto);

    @Mapping(target = "scoreDefinitions", ignore = true)
    ScoreboardDefinitionDto toDto(ScoreboardDefinition entity);
    @Mapping(target = "scoreDefinitions", ignore = true)
    ScoreboardDefinition toEntity(ScoreboardDefinitionDto dto);

    @Mapping(target = "scoreboardDefinition", ignore = true)
    void updateEntityFromDto(ScoreDefinitionDto scoreDefinitionDto, @MappingTarget ScoreDefinition existingScoreDefinition);

}