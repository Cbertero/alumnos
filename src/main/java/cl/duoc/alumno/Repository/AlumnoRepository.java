package cl.duoc.alumno.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import cl.duoc.alumno.Model.AlumnoModel;

@Repository

public interface AlumnoRepository extends JpaRepository<AlumnoModel, Long> {



}

