package com.earthwaranyu.gymapp.repository;

import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.model.ProgramExercise;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProgramRepository {

    private final Map<Long, Program> programs = new LinkedHashMap<>();
    private long nextId = 1;

    public ProgramRepository() {
        Program pushDay = new Program("Push day");
        pushDay.addExercise(new ProgramExercise("Bench Press", 4, 8, 90));
        pushDay.addExercise(new ProgramExercise("Shoulder Press", 3, 10, 60));
        pushDay.addExercise(new ProgramExercise("Tricep Dips", 3, 12, 45));
        save(pushDay);

        Program legDay = new Program("Leg day");
        legDay.addExercise(new ProgramExercise("Squat", 5, 5, 120));
        legDay.addExercise(new ProgramExercise("Lunges", 3, 10, 60));
        legDay.addExercise(new ProgramExercise("Calf Raises", 4, 15, 45));
        save(legDay);
    }

    public Program save(Program program) {
        program.setId(nextId);
        nextId++;
        programs.put(program.getId(), program);
        return program;
    }

    public List<Program> findAll() {
        return new ArrayList<>(programs.values());
    }

    public Program findById(Long id) {
        return programs.get(id);
    }

    public int count() {
        return programs.size();
    }
}
