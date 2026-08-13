package com.openclassrooms.webapp.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "com.openclassrooms.webapp") // Annotation pour indiquer que cette classe est une configuration Spring et qu'elle doit être liée aux propriétés de configuration avec le préfixe spécifié
public class CustomProperties {
    
    private String apiUrl; // Propriété pour stocker l'URL de base de l'API, qui sera injectée à partir des propriétés de configuration

}
