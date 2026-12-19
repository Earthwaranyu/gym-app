package com.earthwaranyu.gymapp.model;

import java.util.ArrayList;
import java.util.List;

public class Program {

    private Long id;
    private String name;
    private List<ProgramExercise> exercises;

   public Program(String name) {
       if (name == null || name.isBlank()) {
           throw new IllegalArgumentException("Program name cannot be empty");
       }
       this.name = name;
       this.exercises = new ArrayList<>();
   }

   public void addExercise(ProgramExercise exercise) {
       exercises.add(exercise);
   }

   public Long getId() {
        return id;
   }

   public void setId(Long id) {
       this.id = id;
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
