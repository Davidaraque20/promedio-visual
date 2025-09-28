
package com.promedio.visual.services;

import com.promedio.visual.model.Estudiantes;

public interface EstudiantesService {
    Estudiantes newEstudiantes (Estudiantes newEstudiantes);
    Iterable<Estudiantes>getAll();
    Estudiantes modifyEstudiantes(Estudiantes estudiantes);
    Boolean deleteEstudiantes(Integer id_estudiante);
}
