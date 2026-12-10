package com.lingosphinx.gamification.mapper;

import com.lingosphinx.gamification.domain.*;
import com.lingosphinx.gamification.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScoreboardMapper {

    @Mapping(target = "experiences", ignore = true)
    ContestantDto toDto(Contestant entity);

    ScoreboardDto toDto(Scoreboard entity);
    Scoreboard toEntity(ScoreboardDto dto);

    @Mapping(target = "scoreDefinitions", ignore = true)
    ScoreboardDefinitionDto toDto(ScoreboardDefinition entity);
    @Mapping(target = "scoreDefinitions", ignore = true)
    ScoreboardDefinition toEntity(ScoreboardDefinitionDto dto);

    @Mapping(target = "scoreboard", ignore = true)
    ScoreDto toDto(Score entity);
    @Mapping(target = "scoreboard", ignore = true)
    Score toEntity(ScoreDto dto);

    @Mapping(target = "score", ignore = true)
    ScoreSnapshotDto toDto(ScoreSnapshot entity);
    @Mapping(target = "score", ignore = true)
    ScoreSnapshot toEntity(ScoreSnapshotDto dto);

    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinitionDto toDto(ScoreDefinition entity);
    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinition toEntity(ScoreDefinitionDto dto);

    @Mapping(target = "contestant", ignore = true)
    @Mapping(target = "definition", ignore = true)
    @Mapping(target = "scores", ignore = true)
    void toEntityFromDto(ScoreboardDto dto, @MappingTarget Scoreboard existingScoreboard);
}
