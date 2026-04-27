package cl.duoc.alumno.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;


@Configuration

public class WebClientConfig {
    @Bean
    public WebClient escuelaWebClient(){
        return WebClient.builder()
                .baseUrl("http://localhost:8081/escuela")
                .build();


    }
}