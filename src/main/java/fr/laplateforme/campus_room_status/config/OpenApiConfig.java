package fr.laplateforme.campus_room_status.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    private final CampusProperties campusProperties;

    public OpenApiConfig(CampusProperties campusProperties) {
        this.campusProperties = campusProperties;
    }

    @Bean
    public OpenAPI campusOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Campus Room Status API")
                        .description("Real-time campus room availability REST API integrated with Google Workspace")
                        .version(campusProperties.api().version())
                        .contact(new Contact()
                                .name("API Support Team")
                                .url("https://github.com/lorenzo-ottaviani/campus-room-status"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("/")
                                .description("Root")
                ));
    }

}
