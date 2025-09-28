package com.promedio.visual.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.promedio.visual.model.Estudiantes;

public interface EstudiantesRepository extends JpaRepository<Estudiantes, Integer> {
}
