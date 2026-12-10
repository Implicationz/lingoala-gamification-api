package com.lingosphinx.gamification.service;

import com.lingosphinx.gamification.dto.ScoreboardDefinitionDto;
import com.lingosphinx.gamification.exception.ResourceNotFoundException;
import com.lingosphinx.gamification.mapper.ScoreboardDefinitionMapper;
import com.lingosphinx.gamification.repository.GoalZoneRepository;
import com.lingosphinx.gamification.repository.ScoreboardDefinitionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ScoreboardDefinitionServiceImpl implements ScoreboardDefinitionService {

    private final ScoreboardDefinitionRepository scoreboardDefinitionRepository;
    private final GoalZoneRepository goalZoneRepository;
    private final ScoreboardDefinitionMapper scoreboardDefinitionMapper;

    @Override
    public Optional<ScoreboardDefinitionDto> findUnique(ScoreboardDefinitionDto scoreboardDefinitionDto) {
        if (scoreboardDefinitionDto.getGoalZone() == null || scoreboardDefinitionDto.getGoalZone().getId() == null) {
            return Optional.empty();
        }
        return scoreboardDefinitionRepository.findByGoalZone_Id(scoreboardDefinitionDto.getGoalZone().getId())
                .map(scoreboardDefinitionMapper::toDto);
    }

    @Override
    public ScoreboardDefinitionDto create(ScoreboardDefinitionDto scoreboardDefinitionDto) {
        var scoreboardDefinition = scoreboardDefinitionMapper.toEntity(scoreboardDefinitionDto);
        if (scoreboardDefinitionDto.getGoalZone() != null && scoreboardDefinitionDto.getGoalZone().getId() != null) {
            scoreboardDefinition.setGoalZone(goalZoneRepository.getReferenceById(scoreboardDefinitionDto.getGoalZone().getId()));
        }
        var saved = scoreboardDefinitionRepository.save(scoreboardDefinition);
        log.info("ScoreboardDefinition created successfully: id={}", saved.getId());
        return scoreboardDefinitionMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ScoreboardDefinitionDto readById(Long id) {
        var scoreboardDefinition = scoreboardDefinitionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ScoreboardDefinition not found"));
        log.info("ScoreboardDefinition read successfully: id={}", id);
        return scoreboardDefinitionMapper.toDto(scoreboardDefinition);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScoreboardDefinitionDto> readAll() {
        var result = scoreboardDefinitionRepository.findAll().stream()
                .map(scoreboardDefinitionMapper::toDto)
                .toList();
        log.info("All scoreboardDefinitions read successfully, count={}", result.size());
        return result;
    }

    @Override
    public ScoreboardDefinitionDto update(Long id, ScoreboardDefinitionDto scoreboardDefinitionDto) {
        var existing = scoreboardDefinitionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ScoreboardDefinition not found"));

        scoreboardDefinitionMapper.updateEntityFromDto(scoreboardDefinitionDto, existing);

        if (scoreboardDefinitionDto.getGoalZone() != null && scoreboardDefinitionDto.getGoalZone().getId() != null) {
            existing.setGoalZone(goalZoneRepository.getReferenceById(scoreboardDefinitionDto.getGoalZone().getId()));
        }

        log.info("ScoreboardDefinition updated successfully: id={}", existing.getId());
        return scoreboardDefinitionMapper.toDto(existing);
    }

    @Override
    public void delete(Long id) {
        scoreboardDefinitionRepository.deleteById(id);
        log.info("ScoreboardDefinition deleted successfully: id={}", id);
    }
}
