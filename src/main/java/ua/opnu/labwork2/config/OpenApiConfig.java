package ua.opnu.labwork2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * OpenApiConfig - Кофігурація OpenAPI/Swagger
 * Налаштування метаданих API та інформації про документацію
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Управління готелем - REST API")
                        .description("REST API для управління системою бронювання готелі. " +
                                "Мета роботи: навчитися проектувати та нашатовувати декларативну документацію для веб-сервісів " +
                                "на базі Spring Boot за допомогою специфікації OpenAPI; навчитися описувати жети валідації для DTO; " +
                                "забезпечення прозорої інтеграції з фронтенд-частиною додатку або тестуванням.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Розробник")
                                .email("developer@hotelapi.local")
                                .url("https://github.com/AlexKim71"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(Arrays.asList(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Локальний сервер розробки (Development)"),
                        new Server()
                                .url("http://localhost:8081")
                                .description("Альтернативний локальний сервер (Testing)")
                ));
    }
}

