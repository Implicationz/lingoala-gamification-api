package com.lingosphinx.gamification.controller;

import com.lingosphinx.gamification.dto.ScoreboardDefinitionDto;
import com.lingosphinx.gamification.service.ScoreboardDefinitionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scoreboard-definition")
@RequiredArgsConstructor
@Tag(name = "ScoreboardDefinition API")
public class ScoreboardDefinitionController {

    private final ScoreboardDefinitionService scoreboardDefinitionService;

    @PostMapping
    public ResponseEntity<ScoreboardDefinitionDto> create(@RequestBody @Valid ScoreboardDefinitionDto scoreboardDefinition) {
        var result = scoreboardDefinitionService.findOrCreate(scoreboardDefinition);
        var status = result.created() ? HttpStatus.CREATED : HttpStatus.OK;
        return ResponseEntity.status(status).body(result.value());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScoreboardDefinitionDto> readById(@PathVariable Long id) {
        return ResponseEntity.ok(scoreboardDefinitionService.readById(id));
    }

    @GetMapping
    public ResponseEntity<List<ScoreboardDefinitionDto>> readAll() {
        return ResponseEntity.ok(scoreboardDefinitionService.readAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScoreboardDefinitionDto> update(@PathVariable Long id, @RequestBody @Valid ScoreboardDefinitionDto scoreboardDefinition) {
        return ResponseEntity.ok(scoreboardDefinitionService.update(id, scoreboardDefinition));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        scoreboardDefinitionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
