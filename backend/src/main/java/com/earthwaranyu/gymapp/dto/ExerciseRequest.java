package com.earthwaranyu.gymapp.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ExerciseRequest(
        @NotBlank(message = "Exercise name is required")
        String name,

        @Min(value = 1, message = "Sets must be at least 1")
        int sets,

        @Min(value = 1, message = "Reps must be at least 1")
        int reps,

        @Min(value = 0, message = "Rest time cannot be negative")
        int restSeconds
) {
}
