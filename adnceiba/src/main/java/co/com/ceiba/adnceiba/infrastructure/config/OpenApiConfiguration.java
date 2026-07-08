package co.com.ceiba.adnceiba.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfiguration {

    private static final String API_TITULO = "API Gestión de Personas";
    private static final String API_VERSION = "1.0.0";
    private static final String API_DESCRIPCION = """
            API REST desarrollada como evidencia del ADN Ceiba.
            
            Esta API permite realizar operaciones CRUD sobre personas,
            búsquedas avanzadas, paginación, ordenamiento y filtros dinámicos
            implementando Arquitectura Hexagonal.
            """;

    private static final String NOMBRE_CONTACTO = "Juan Esteban García Castro";
    private static final String EMAIL_CONTACTO = "juan.garcia@ceiba.com";

    private static final String FRAMEWORK = "framework -> spring boot (v3.5.11)";
    private static final String BD = "postgreSQL";
    private static final String JAVA = "JAVA 17";
    private static final String JACOCO = "jacoco-maven-plugin (0.8.12)";

    @Bean
    public OpenAPI customOpenAPI() {

        Contact contact = new Contact()
                .name(NOMBRE_CONTACTO)
                .email(EMAIL_CONTACTO);

        License license = new License()
                .name(FRAMEWORK)
                .name(BD)
                .name(JAVA)
                .name(JACOCO);

        Info info = new Info()
                .title(API_TITULO)
                .version(API_VERSION)
                .description(API_DESCRIPCION)
                .contact(contact)
                .license(license);

        return new OpenAPI()
                .info(info);
    }
}
    

