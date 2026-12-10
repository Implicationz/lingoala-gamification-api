package com.lingosphinx.gamification.service;

import com.lingosphinx.gamification.domain.Contestant;
import com.lingosphinx.gamification.domain.ScoreboardDefinition;
import com.lingosphinx.gamification.dto.ScoreboardDto;
import com.lingosphinx.gamification.exception.ResourceNotFoundException;
import com.lingosphinx.gamification.mapper.ScoreboardMapper;
import com.lingosphinx.gamification.repository.ContestantRepository;
import com.lingosphinx.gamification.repository.ScoreboardDefinitionRepository;
import com.lingosphinx.gamification.repository.ScoreboardRepository;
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
public class ScoreboardServiceImpl implements ScoreboardService {

    private final ScoreboardRepository scoreboardRepository;
    private final ContestantRepository contestantRepository;
    private final ScoreboardDefinitionRepository scoreboardDefinitionRepository;
    private final ScoreboardMapper scoreboardMapper;

    @Override
    public ScoreboardDto create(ScoreboardDto scoreboardDto) {
        var scoreboard = scoreboardMapper.toEntity(scoreboardDto);
        scoreboard.setContestant(findContestant(scoreboardDto));
        scoreboard.setDefinition(findDefinition(scoreboardDto));
        var saved = scoreboardRepository.save(scoreboard);
        log.info("Scoreboard created successfully: id={}", saved.getId());
        return scoreboardMapper.toDto(saved);
    }

    @Override
    public Optional<ScoreboardDto> findUnique(ScoreboardDto scoreboardDto) {
        return scoreboardRepository.findByContestantAndDefinition(findContestant(scoreboardDto), findDefinition(scoreboardDto))
                .map(scoreboardMapper::toDto);
    }

    private Contestant findContestant(ScoreboardDto scoreboardDto) {
        return contestantRepository.getReferenceById(scoreboardDto.getContestant().getId());
    }

    private ScoreboardDefinition findDefinition(ScoreboardDto scoreboardDto) {
        return scoreboardDefinitionRepository.getReferenceById(scoreboardDto.getDefinition().getId());
    }

    @Override
    @Transactional(readOnly = true)
    public ScoreboardDto readById(Long id) {
        var scoreboard = scoreboardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scoreboard not found"));
        log.info("Scoreboard read successfully: id={}", id);
        return scoreboardMapper.toDto(scoreboard);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScoreboardDto> readAll() {
        var result = scoreboardRepository.findAll().stream()
                .map(scoreboardMapper::toDto)
                .toList();
        log.info("All scoreboards read successfully, count={}", result.size());
        return result;
    }

    @Override
    public ScoreboardDto update(Long id, ScoreboardDto scoreboardDto) {
        var existing = scoreboardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scoreboard not found"));
        scoreboardMapper.toEntityFromDto(scoreboardDto, existing);
        applyReferences(existing, scoreboardDto);
        log.info("Scoreboard updated successfully: id={}", existing.getId());
        return scoreboardMapper.toDto(existing);
    }

    @Override
    public void delete(Long id) {
        scoreboardRepository.deleteById(id);
        log.info("Scoreboard deleted successfully: id={}", id);
    }

    private void applyReferences(com.lingosphinx.gamification.domain.Scoreboard scoreboard, ScoreboardDto dto) {
        if (dto.getContestant() != null && dto.getContestant().getId() != null) {
            scoreboard.setContestant(contestantRepository.getReferenceById(dto.getContestant().getId()));
        }
        if (dto.getDefinition() != null && dto.getDefinition().getId() != null) {
            scoreboard.setDefinition(scoreboardDefinitionRepository.getReferenceById(dto.getDefinition().getId()));
        }
    }
}
