package br.senac.sp.cursos.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI cursosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Matrículas")
                        .description("API para gerenciamento de alunos, cursos e matrículas.")
                        .version("1.0.0"));
    }
}
