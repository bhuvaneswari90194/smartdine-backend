
package com.smartdine.smartdine_backend;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins(
                            "https://smartdine-frontend-rho.vercel.app",
                            "https://smartdine-frontend-git-main-bhuvaneswari90194s-projects.vercel.app",
                             "https://smartdine-frontend-gamma.vercel.app",
                            "https://smartdine-frontend-69c65sgsv-prudhviraj0593s-projects.vercel.app",
                            "https://smartdine-frontend-qxjudv9ug-bhuvaneswari90194s-projects.vercel.app"
                        )
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }
}
