package cl.duoc.alumno.Service;

import cl.duoc.alumno.DTO.AlumnoDTO;
import cl.duoc.alumno.DTO.EscuelaDTO;
import cl.duoc.alumno.Model.AlumnoModel;
import cl.duoc.alumno.Repository.AlumnoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class AlumnoService {
    private final AlumnoRepository alumnoRepository;
    private final EscuelaService escuelaService;
    public AlumnoService(AlumnoRepository alumnoRepository, EscuelaService escuelaService){
        this.alumnoRepository = alumnoRepository;
        this.escuelaService = escuelaService;
    }

    public AlumnoDTO guardar (AlumnoDTO alumnoDTO){
       AlumnoModel entity = AlumnoModel.builder()
                .rut(alumnoDTO.getRut())
                .nombre(alumnoDTO.getNombre())
                .apellido(alumnoDTO.getApellido())
                .fechaIngreso(alumnoDTO.getFechaIngreso())
                .email(alumnoDTO.getEmail())
                .telefono(alumnoDTO.getTelefono())
                .escuelaId(alumnoDTO.getEscuelaId())
                .build();
       EscuelaDTO escuela = escuelaService.obtenerEscuela(entity.getEscuelaId());

        AlumnoModel saved = alumnoRepository.save(entity);

        AlumnoDTO response = alumnoDTO.builder()
                .id(saved.getId())
                .rut(saved.getRut())
                .nombre(saved.getNombre())
                .apellido(saved.getApellido())
                .fechaIngreso(saved.getFechaIngreso())
                .email(saved.getEmail())
                .telefono(saved.getTelefono())
                .escuelaId(saved.getEscuelaId())
                .escuela(escuela)
                .build();

        return response;

    }

    public List<AlumnoDTO> mostrarTodos (){
        List<AlumnoModel> lista = alumnoRepository.findAll();
        return lista.stream().map(alumno -> {
            EscuelaDTO escuelainfo = escuelaService.obtenerEscuela(alumno.getEscuelaId());
            return AlumnoDTO.builder()
                .id(alumno.getId())
                .rut(alumno.getRut())
                .nombre(alumno.getNombre())
                .apellido(alumno.getApellido())
                .fechaIngreso(alumno.getFechaIngreso())
                .email(alumno.getEmail())
                .telefono(alumno.getTelefono())
                .escuelaId(alumno.getEscuelaId())
                .escuela(escuelainfo)
                .build();
                }).collect(Collectors.toList());


    }

    public AlumnoDTO buscarID (Long id){
       AlumnoModel alumno = alumnoRepository.findById(id).orElseThrow(() -> new RuntimeException("No Encontrado"));
       EscuelaDTO escuela = escuelaService.obtenerEscuela(alumno.getEscuelaId());
        return AlumnoDTO.builder()
                .id(alumno.getId())
                .rut(alumno.getRut())
                .nombre(alumno.getNombre())
                .apellido(alumno.getApellido())
                .fechaIngreso(alumno.getFechaIngreso())
                .email(alumno.getEmail())
                .telefono(alumno.getTelefono())
                .escuelaId(alumno.getEscuelaId())
                .escuela(escuela)
                .build();
    }

    public boolean borrar (Long id){
        if (alumnoRepository.existsById(id)){
            alumnoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public AlumnoDTO actualizar (Long id,AlumnoDTO alumnoDTO){
        AlumnoModel alumno = alumnoRepository.findById(id).orElseThrow(() -> new RuntimeException("No Encontrado"));
        alumno.setRut(alumnoDTO.getRut());
        alumno.setNombre(alumnoDTO.getNombre());
        alumno.setApellido(alumnoDTO.getApellido());
        alumno.setFechaIngreso(alumnoDTO.getFechaIngreso());
        alumno.setEmail(alumnoDTO.getEmail());
        alumno.setTelefono(alumnoDTO.getTelefono());
        alumno.setEscuelaId(alumnoDTO.getEscuelaId());

        AlumnoModel updated = alumnoRepository.save(alumno);

        return alumnoDTO.builder()
                .id(updated.getId())
                .rut(updated.getRut())
                .nombre(updated.getNombre())
                .apellido(updated.getApellido())
                .fechaIngreso(updated.getFechaIngreso())
                .email(updated.getEmail())
                .telefono(updated.getTelefono())
                .escuelaId(updated.getEscuelaId())
                .build();
    }


}
