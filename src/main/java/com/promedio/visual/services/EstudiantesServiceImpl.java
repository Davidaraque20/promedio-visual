package com.promedio.visual.services;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.promedio.visual.repository.EstudiantesRepository;
import com.promedio.visual.model.Estudiantes;

@Service
public class EstudiantesServiceImpl implements EstudiantesService {
    
    @Autowired
    private EstudiantesRepository estudiantesRepository;

    @Override
    public Estudiantes newEstudiantes(Estudiantes newEstudiantes) {
        return estudiantesRepository.save(newEstudiantes);
    }
    
    @Override
    public Iterable<Estudiantes> getAll() {
        return this.estudiantesRepository.findAll();
    }
    
    @Override
    public Estudiantes modifyEstudiantes(Estudiantes estudiantes) {
        Optional<Estudiantes> estudiantesEncontrado = this.estudiantesRepository.findById(estudiantes.getId_Estudiante());
        
        if (estudiantesEncontrado.isPresent()) {
            Estudiantes e = estudiantesEncontrado.get();
            e.setNombre(estudiantes.getNombre());
            e.setApellido(estudiantes.getApellido());
            e.setDocumento(estudiantes.getDocumento());
            e.setFecha_nacimiento(estudiantes.getFecha_nacimiento());
            e.setGrado(estudiantes.getGrado());
            e.setMateria(estudiantes.getMateria());
            return this.newEstudiantes(e);
        }
        
        return null;
    }
    
    @Override
    public Boolean deleteEstudiantes(Integer id_estudiante) {
        this.estudiantesRepository.deleteById(id_estudiante);
        return true;
    }
}
