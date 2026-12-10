package com.lingosphinx.gamification.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ScoreboardDefinitionDto {

    private Long id;
    private GoalZoneDto goalZone;
    @Builder.Default
    private List<ScoreDefinitionDto> scoreDefinitions = new ArrayList<>();
}
