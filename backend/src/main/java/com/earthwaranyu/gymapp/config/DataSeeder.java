package com.earthwaranyu.gymapp.config;

import com.earthwaranyu.gymapp.model.Program;
import com.earthwaranyu.gymapp.model.ProgramExercise;
import com.earthwaranyu.gymapp.repository.ProgramRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProgramRepository programRepository;

    public DataSeeder(ProgramRepository programRepository) {
        this.programRepository = programRepository;
    }

    @Override
    public void run(String... args) {
        if (programRepository.count() > 0) {
            return;
        }

        Program pushDay = new Program("Push Day");
        pushDay.addExercise(new ProgramExercise("Bench Press", 4, 8, 90));
        pushDay.addExercise(new ProgramExercise("Shoulder Press", 3, 10, 60));
        pushDay.addExercise(new ProgramExercise("Tricep Dips", 3, 12, 45));
        programRepository.save(pushDay);

        Program legDay = new Program("Leg Day");
        legDay.addExercise(new ProgramExercise("Squat", 5, 5, 120));
        legDay.addExercise(new ProgramExercise("Lunges", 3, 10, 60));
        legDay.addExercise(new ProgramExercise("Calf Raises", 4, 15, 45));
        programRepository.save(legDay);
    }
}
