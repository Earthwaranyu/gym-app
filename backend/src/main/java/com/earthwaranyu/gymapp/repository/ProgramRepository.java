package com.earthwaranyu.gymapp.repository;

import com.earthwaranyu.gymapp.model.Program;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProgramRepository extends JpaRepository<Program, Long> {
    List<Program> findByNameContainingIgnoreCase(String name);
}
