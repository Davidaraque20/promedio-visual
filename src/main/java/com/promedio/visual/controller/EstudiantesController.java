package com.promedio.visual.controller;

import com.promedio.visual.model.Estudiantes;
import com.promedio.visual.services.EstudiantesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")
public class EstudiantesController {
     
    @Autowired
    private EstudiantesService estudiantesService;
    
    @PostMapping("/nuevo")
    public Estudiantes newEstudiantes(@RequestBody Estudiantes newEstudiantes){
        return this.estudiantesService.newEstudiantes(newEstudiantes);
    } 
   
    @GetMapping("/mostrar")
    public Iterable<Estudiantes> getAll(){   
        return estudiantesService.getAll();          
    }
   
    @PostMapping("/modificar")
    public Estudiantes updateEstudiantes(@RequestBody Estudiantes estudiantes){
        return this.estudiantesService.modifyEstudiantes(estudiantes);
    }
   
    @PostMapping("/eliminar/{id}")
    public Boolean deleteEstudiantes(@PathVariable("id") Integer id){
        return this.estudiantesService.deleteEstudiantes(id);
    }
}


