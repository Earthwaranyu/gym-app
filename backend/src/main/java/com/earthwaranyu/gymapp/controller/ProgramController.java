package com.earthwaranyu.gymapp.controller;

import com.earthwaranyu.gymapp.dto.ExerciseRequest;
import com.earthwaranyu.gymapp.dto.ProgramRequest;
import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.service.ProgramService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/programs")
@CrossOrigin(origins = "http://localhost:5173")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<Program> getAllPrograms() {
        return programService.getAllPrograms();
    }

    @GetMapping("/{id}")
    public Program getProgramById(@PathVariable("id") Long id) {
        return programService.getProgramById(id);
    }

    @GetMapping("/count")
    public long countPrograms() {
        return programService.countPrograms();
    }

    @GetMapping("/search")
    public List<Program> searchPrograms(@RequestParam("name") String name) {
        return programService.searchPrograms(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Program createProgram(@Valid @RequestBody ProgramRequest request) {
        return programService.createProgram(request);
    }

    @PostMapping("/{id}/exercises")
    @ResponseStatus(HttpStatus.CREATED)
    public Program addExercise(@PathVariable("id") Long id, @Valid @RequestBody ExerciseRequest request) {
        return programService.addExercise(id, request);
    }

    @PutMapping("/{id}")
    public Program updateProgram(@PathVariable("id") Long id, @Valid @RequestBody ProgramRequest request) {
        return programService.updateProgram(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProgram(@PathVariable("id") Long id) {
        programService.deleteProgram(id);
    }
}
