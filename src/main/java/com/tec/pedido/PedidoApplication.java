package com.tec.pedido;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class PedidoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PedidoApplication.class, args);
	}
	
	@Configuration
    public class CorsConfig {

        @Bean
        public WebMvcConfigurer corsConfigurer() {
            return new WebMvcConfigurer() {
            	 @Override
                 public void addCorsMappings(CorsRegistry registry) {
                     registry.addMapping("/**")
                             // CORREGIDO: Usar allowedOriginPatterns en lugar de allowedOrigins
 		                    .allowedOriginPatterns(
 		                    	    "http://localhost:*",           // Cualquier puerto en localhost
 		                    	    "http://127.0.0.1:*",          // Cualquier puerto en 127.0.0.1
 		                    	    "http://192.168.*.*:*",        // Cualquier puerto en red local
 		                    	    "http://10.*.*.*:*",           
 		                    	    "http://172.16.*.*:*"          
 		                    	)
                             .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                             .allowedHeaders("*")
                             .allowCredentials(false)  // CAMBIADO: false para evitar conflictos
                             .maxAge(3600);
                 }
            };
        }
    }
}