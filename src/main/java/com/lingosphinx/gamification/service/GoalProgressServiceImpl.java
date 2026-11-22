package com.lingosphinx.gamification.service;

import com.lingosphinx.gamification.domain.GoalProgress;
import com.lingosphinx.gamification.dto.GoalProgressDto;
import com.lingosphinx.gamification.event.GoalCompletedEvent;
import com.lingosphinx.gamification.event.GoalProgressCreatedEvent;
import com.lingosphinx.gamification.exception.ResourceNotFoundException;
import com.lingosphinx.gamification.mapper.GoalProgressMapper;
import com.lingosphinx.gamification.repository.GoalProgressRepository;
import com.lingosphinx.gamification.repository.GoalRepository;
import com.lingosphinx.gamification.repository.ObjectiveRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class GoalProgressServiceImpl implements GoalProgressService {

    private final GoalRepository goalRepository;
    private final GoalProgressRepository goalProgressRepository;
    private final GoalProgressMapper goalProgressMapper;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    public GoalProgressDto create(GoalProgressDto goalProgressDto) {
        var progress = goalProgressMapper.toEntity(goalProgressDto);
        var goal = goalRepository.findById(progress.getGoal().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Goal not found"));
        progress.setGoal(goal);
        var savedProgress = goalProgressRepository.save(progress);
        log.info("Progress created successfully: id={}", savedProgress.getId());
        return goalProgressMapper.toDto(savedProgress);
    }

    @Override
    public void applyPending() {
        var totalApplied = 0;
        var run = 1;

        while (true) {
            var pending = goalProgressRepository.findTop100ByPropagatedAtIsNullOrderByIdAsc();
            if(pending.isEmpty()) {
                break;
            }
            log.info("Starting pending progress run={}, batchSize={}", run, pending.size());
            pending.forEach(this::apply);
            totalApplied += pending.size();
            run++;
        }
        if (totalApplied > 0) {
            log.info("Applied pending progress, total={}", totalApplied);
        }
    }

    private void apply(GoalProgress progress) {
        var goal = progress.getGoal();

        if (goal.canApply(progress)) {
            var wasComplete = goal.isComplete();
            goal.apply(progress);
            // Synchronous, same transaction; propagated parent progress is only saved and applied on the next run.
            eventPublisher.publishEvent(new GoalProgressCreatedEvent(progress));

            if (!wasComplete && goal.isComplete()) {
                eventPublisher.publishEvent(new GoalCompletedEvent(goal, progress));
            }
        }

        progress.setPropagatedAt(Instant.now());
        goalProgressRepository.save(progress);
    }

    @Override
    @Transactional(readOnly = true)
    public GoalProgressDto readById(Long id) {
        var progress = goalProgressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progress not found"));
        log.info("Progress read successfully: id={}", id);
        return goalProgressMapper.toDto(progress);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GoalProgressDto> readAll(Long goalId) {
        var progresses = goalId == null
                ? goalProgressRepository.findAll()
                : goalProgressRepository.findAllByGoalId(goalId);
        var result = progresses.stream()
                .map(goalProgressMapper::toDto)
                .toList();
        log.info("All progresss read successfully, count={}", result.size());
        return result;
    }

    @Override
    public GoalProgressDto update(Long id, GoalProgressDto goalProgressDto) {
        var existingProgress = goalProgressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Progress not found"));

        goalProgressMapper.toEntityFromDto(goalProgressDto, existingProgress);
        log.info("Progress updated successfully: id={}", existingProgress.getId());
        return goalProgressMapper.toDto(existingProgress);
    }

    @Override
    public void delete(Long id) {
        goalProgressRepository.deleteById(id);
        log.info("Progress deleted successfully: id={}", id);
    }
}