package uz.brb.payment_service.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "PAYMENT SERVICE",
                version = "2.6.0",
                description = "PAYMENT SERVICE Documentation"),
        servers = @Server(url = "http://localhost:2249", description = "Local Server")
//        security = @SecurityRequirement(name = "bearerAuth")
)
//@SecurityScheme(
//        name = "bearerAuth",
//        type = SecuritySchemeType.HTTP,
//        scheme = "bearer",
//        bearerFormat = "JWT", // Optional: Defines the format (JWT)
//        in = SecuritySchemeIn.HEADER,
//        paramName = "Authorization"
//)
public class SwaggerConfig {

}