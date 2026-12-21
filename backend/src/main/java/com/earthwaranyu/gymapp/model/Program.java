package com.earthwaranyu.gymapp.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "programs")
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "program_id")
    @OrderBy("id")

    private List<ProgramExercise> exercises = new ArrayList<>();

    protected Program() {
    }

    public Program(String name) {
       rename(name);
    }

    public void rename(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Program name cannot be empty");
        }
        this.name = name;
    }

    public void addExercise(ProgramExercise exercise) {
       exercises.add(exercise);
    }

    public void clearExercises() {
        exercises.clear();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
       return name;
    }

    public List<ProgramExercise> getExercises() {
       return List.copyOf(exercises);
    }

    public int getTotalSets() {
       int total = 0;
       for (ProgramExercise exercise : exercises) {
            total = total + exercise.getSets();
       }
       return total;
    }

    public int getTotalRestSeconds(){
       int total = 0;
       for (ProgramExercise exercise : exercises) {
           total = total + exercise.getSets() * exercise.getRestSeconds();
       }
       return total;
    }

    public void printProgram(){
       System.out.println("Program: " + name);
       for (ProgramExercise exercise : exercises) {
           System.out.println("  - " + exercise);
       }
       System.out.println("Total sets: " + getTotalSets());
    }
}
