package com.lingosphinx.gamification.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ScoreboardDto {

    private Long id;
    private ContestantDto contestant;
    private ScoreboardDefinitionDto definition;
    @Builder.Default
    private List<ScoreDto> scores = new ArrayList<>();
}
