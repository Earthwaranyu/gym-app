package com.earthwaranyu.gymapp.service;

import com.earthwaranyu.gymapp.dto.ExerciseRequest;
import com.earthwaranyu.gymapp.dto.ProgramRequest;
import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.model.ProgramExercise;
import com.earthwaranyu.gymapp.repository.ProgramRepository;
import jakarta.transaction.Transactional;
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

    @Transactional
    public Program createProgram(ProgramRequest request) {
        Program program = new Program(request.name());
        addExercisesFromRequest(program, request);
        return programRepository.save(program);
    }

    @Transactional
    public Program updateProgram(Long id, ProgramRequest request) {
        Program program = getProgramById(id);
        program.rename(request.name());
        program.clearExercises();
        addExercisesFromRequest(program, request);
        return programRepository.save(program);
    }

    @Transactional
    public void deleteProgram(Long id) {
        Program program = getProgramById(id);
        programRepository.delete(program);
    }

    @Transactional
    public Program addExercise(Long id, ExerciseRequest request) {
        Program program = getProgramById(id);
        program.addExercise(new ProgramExercise(
                request.name(), request.sets(), request.reps(), request.restSeconds()
        ));
        return programRepository.save(program);
    }

    private void addExercisesFromRequest(Program program, ProgramRequest request) {
        for (ExerciseRequest exerciseRequest : request.exercises()) {
            ProgramExercise exercise = new ProgramExercise(
                    exerciseRequest.name(),
                    exerciseRequest.sets(),
                    exerciseRequest.reps(),
                    exerciseRequest.restSeconds()
            );
            program.addExercise(exercise);
        }
    }
}
