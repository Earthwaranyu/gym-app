package com.earthwaranyu.gymapp.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ProgramRequest(
        @NotBlank(message = "Program name is required")
        String name,

        @NotNull(message = "Exercises list is required")
        @Valid
        List<ExerciseRequest> exercises
) {
}
