package com.earthwaranyu.gymapp.service;

import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.repository.ProgramRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository programRepository){
        this.programRepository = programRepository;
    }

    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }

    public Program getProgramById(Long id) {
        return programRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Program " + id + " not found"));
    }

    public long countPrograms() {
        return programRepository.count();
    }

    public List<Program> searchPrograms(String name) {
        return programRepository.findByNameContainingIgnoreCase(name);
    }
}
