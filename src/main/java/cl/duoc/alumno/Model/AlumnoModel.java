package cl.duoc.alumno.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alumno")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlumnoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "rut", unique = true,length = 13, nullable = false)
    private String rut;
    @Column(name = "nombre",nullable = false)
    private String nombre;
    @Column(name = "apellido",nullable = false)
    private String apellido;
    @Column(name = "fecha ingreso",nullable = false)
    private String fechaIngreso;
    @Column(name = "email",nullable = false)
    private String email;
    @Column(name = "telefono",nullable = false)
    private String telefono;
    @Column(name = "Escuela Id",nullable = false)
    private Long escuelaId;

}
