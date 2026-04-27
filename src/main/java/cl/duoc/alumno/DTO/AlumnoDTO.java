package cl.duoc.alumno.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor


public class AlumnoDTO {

    private Long id;
    private String rut;
    private String nombre;
    private String apellido;
    private String fechaIngreso;
    private String email;
    private String telefono;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Long escuelaId;
    private EscuelaDTO escuela;


}

