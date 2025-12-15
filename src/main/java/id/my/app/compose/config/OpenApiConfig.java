package id.my.app.compose.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Devices API",
        version = "1.0",
        description = "REST API for managing devices"
    )
)
public class OpenApiConfig {
}
