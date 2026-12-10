package com.lingosphinx.gamification.mapper;

import com.lingosphinx.gamification.domain.Score;
import com.lingosphinx.gamification.domain.ScoreDefinition;
import com.lingosphinx.gamification.domain.ScoreSnapshot;
import com.lingosphinx.gamification.domain.Scoreboard;
import com.lingosphinx.gamification.dto.ScoreDefinitionDto;
import com.lingosphinx.gamification.dto.ScoreDto;
import com.lingosphinx.gamification.dto.ScoreSnapshotDto;
import com.lingosphinx.gamification.dto.ScoreboardDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ScoreMapper {
    ScoreDto toDto(Score entity);
    Score toEntity(ScoreDto dto);

    @Mapping(target = "scores", ignore = true)
    @Mapping(target = "contestant", ignore = true)
    ScoreboardDto toDto(Scoreboard entity);
    @Mapping(target = "scores", ignore = true)
    @Mapping(target = "contestant", ignore = true)
    Scoreboard toEntity(ScoreboardDto dto);

    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinitionDto toDto(ScoreDefinition entity);
    @Mapping(target = "scoreboardDefinition", ignore = true)
    ScoreDefinition toEntity(ScoreDefinitionDto dto);

    @Mapping(target = "score", ignore = true)
    ScoreSnapshotDto toDto(ScoreSnapshot entity);
    @Mapping(target = "score", ignore = true)
    ScoreSnapshot toEntity(ScoreSnapshotDto dto);

    @Mapping(target = "scoreboard", ignore = true)
    void toEntityFromDto(ScoreDto scoreDto, @MappingTarget Score existingScore);
}