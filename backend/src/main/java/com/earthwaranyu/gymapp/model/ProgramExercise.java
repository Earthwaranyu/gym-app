package com.earthwaranyu.gymapp.model;

public class ProgramExercise {
    private String name;
    private int sets;
    private int reps;
    private int restSeconds;

    public ProgramExercise(String name, int sets, int reps, int restSeconds) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Exercise name cannot be empty");
        }
        if (sets <= 0 || reps <= 0) {
            throw new IllegalArgumentException("Sets and reps must be greater than 0");
        }
        if (restSeconds < 0) {
            throw new IllegalArgumentException("Rest time cannot be negative");
        }
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.restSeconds = restSeconds;
    }

    public String getName() {
        return name;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public int getRestSeconds() {
        return restSeconds;
    }

    @Override
    public String toString() {
        return name + ": " + sets + " sets x " + reps + " reps, rest " + restSeconds + "s";
    }
}
