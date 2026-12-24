package com.earthwaranyu.gymapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProgramTest {

    @Test
    void totalSetsAddsTheSetsOfEveryExercise() {
        Program program = new Program("Push Day");
        program.addExercise(new ProgramExercise("Bench Press", 4, 8, 90));
        program.addExercise(new ProgramExercise("Shoulder Press", 3, 10, 60));

        int result = program.getTotalSets();

        assertEquals(7, result);
    }

    @Test
    void totalRestIsSetsTimesRestForEveryExercise() {
        Program program = new Program("Push Day");
        program.addExercise(new ProgramExercise("Bench Press", 4, 8, 90));
        program.addExercise(new ProgramExercise("Shoulder Press", 3, 10, 60));

        int result = program.getTotalRestSeconds();

        assertEquals(540, result);
    }

    @Test
    void newProgramHasNoSets() {
        Program program = new Program("Empty Day");

        assertEquals(0, program.getTotalSets());
    }

    @Test
    void blankProgramNameIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Program("  "));
    }

    @Test
    void exerciseWithZeroSetsIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new ProgramExercise("Squat", 0, 5, 60));
    }
}
