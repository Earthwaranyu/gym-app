package com.earthwaranyu.gymapp.controller;

import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.service.ProgramService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public int countPrograms() {
        return programService.countPrograms();
    }
}
