package cl.duoc.alumno.DTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class EscuelaDTO {


    private Long id;
    private String nombreEscuela;
    private String direccion;


}
