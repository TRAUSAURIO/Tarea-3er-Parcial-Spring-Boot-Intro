package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
public class EstudianteController {

    @GetMapping("/estudiante")
    public Estudiante getEstudiante() {
        return new Estudiante(1L, "Nombre del estudiante", "Ingeniería de Software", 5);
    }

    @GetMapping("/estudiantes")
    public List<Estudiante> getEstudiantes() {
        return List.of(
                new Estudiante(1L, "Ronald Hurtado", "Ingeniería de Software", 5),
                new Estudiante(2L, "Ana Gómez", "Ingeniería de Sistemas", 3),
                new Estudiante(3L, "Carlos Pérez", "Ciencia de Datos", 7),
                new Estudiante(4L, "María Rodríguez", "Ciberseguridad", 4),
                new Estudiante(5L, "Juan Castro", "Inteligencia Artificial", 6),
                new Estudiante(6L, "Laura Beltrán", "Ingeniería de Software", 8),
                new Estudiante(7L, "David López", "Ingeniería de Software", 9),
                new Estudiante(8L, "Carla Sánchez", "Ciencia de Datos", 10),
                new Estudiante(9L, "Pedro Martínez", "Ingeniería de Software", 1),
                new Estudiante(10L, "Luisa González", "Ingeniería de Sistemas", 2));
    }
}
