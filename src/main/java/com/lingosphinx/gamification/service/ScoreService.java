package com.lingosphinx.gamification.service;

import com.lingosphinx.gamification.dto.ScoreDto;

public interface ScoreService extends CrudService<ScoreDto> {

    ScoreDto readByZoneAndType(String zone, String type);
}
