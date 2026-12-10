package com.lingosphinx.gamification.controller;

import com.lingosphinx.gamification.dto.ScoreboardDto;
import com.lingosphinx.gamification.service.ScoreboardService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scoreboard")
@RequiredArgsConstructor
@Tag(name = "Scoreboard API")
public class ScoreboardController {

    private final ScoreboardService scoreboardService;

    @PostMapping
    public ResponseEntity<ScoreboardDto> create(@RequestBody @Valid ScoreboardDto scoreboard) {
        var result = scoreboardService.findOrCreate(scoreboard);
        var status = result.created() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(result.value());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScoreboardDto> readById(@PathVariable Long id) {
        return ResponseEntity.ok(scoreboardService.readById(id));
    }

    @GetMapping
    public ResponseEntity<List<ScoreboardDto>> readAll() {
        return ResponseEntity.ok(scoreboardService.readAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScoreboardDto> update(@PathVariable Long id, @RequestBody @Valid ScoreboardDto scoreboard) {
        return ResponseEntity.ok(scoreboardService.update(id, scoreboard));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        scoreboardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
