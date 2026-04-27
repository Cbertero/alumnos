package cl.duoc.alumno.Controller;

import cl.duoc.alumno.DTO.AlumnoDTO;
import cl.duoc.alumno.Service.AlumnoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class AlumnoController {

    private AlumnoService alumnoService;
    public AlumnoController(AlumnoService alumnoService){
        this.alumnoService = alumnoService;
    }
    @PostMapping("/alumnos")
    public AlumnoDTO guardar (@RequestBody AlumnoDTO alumno){
        return alumnoService.guardar(alumno);
    }
    @GetMapping ("/alumnos")
    public List<AlumnoDTO> mostrarTodos () {
        return alumnoService.mostrarTodos();
    }

    @GetMapping ("/alumnos/{id}")
    public AlumnoDTO buscarID (@PathVariable Long id){
        return alumnoService.buscarID(id);
    }

    @DeleteMapping ("/alumnos/{id}")
    public String borrar (@PathVariable Long id){
        return alumnoService.borrar(id)?"Eliminado":"Error Al Eliminar";
    }

    @PutMapping ("/alumnos/{id}")
    public AlumnoDTO actualizar (@PathVariable Long id, @RequestBody AlumnoDTO alumno){
        return alumnoService.actualizar(id,alumno);
    }
}
