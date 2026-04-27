package cl.duoc.alumno.Service;


import cl.duoc.alumno.DTO.EscuelaDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service

public class EscuelaService {

    private final WebClient webClient;
    public EscuelaService (WebClient escuelaWebClient){
        this.webClient = escuelaWebClient;

    }
public EscuelaDTO obtenerEscuela (long id) {
    try {
        return webClient.get()
                .uri("/escuela/{id}", id)
                .retrieve()
                .bodyToMono(EscuelaDTO.class)
                .block(); // Esto hace la magia de esperar la respuesta del puerto 8081
    } catch (Exception e) {
        System.err.println("Error llamando a Escuela: " + e.getMessage());
        return null;
    }


}


}
