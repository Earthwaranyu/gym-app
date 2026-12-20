package com.earthwaranyu.gymapp.controller;

import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.service.ProgramService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/programs")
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
}
