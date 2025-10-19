package dev.annopud.stream_response_demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Apply to all paths
            .allowedOrigins("*") // Specific origins
            .allowedMethods("GET", "POST", "PUT", "DELETE") // Allowed HTTP methods
            .allowedHeaders("*") // Allowed request headers
            .allowCredentials(false) // Allow sending credentials (cookies, HTTP authentication)
            .maxAge(3600); // Max age for pre-flight requests in seconds
    }
}