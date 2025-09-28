package com.promedio.visual.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Estudiantes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //  Esto genera el ID en MySQL
    @Column
    private int id_Estudiante;

    @Column
    private String nombre;

    @Column
    private String apellido;

    @Column
    private int documento;

    @Column
    private LocalDate fecha_nacimiento;

    @Column
    private int grado;

    @Column
    private String materia;  
}
