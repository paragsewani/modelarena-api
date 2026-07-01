package com.modelarena;

import com.modelarena.config.ModelArenaProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableConfigurationProperties(ModelArenaProperties.class)
@EnableCaching
@EnableAsync
public class ModelArenaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ModelArenaApplication.class, args);
    }
}
