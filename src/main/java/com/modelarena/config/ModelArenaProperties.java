package com.modelarena.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "modelarena")
public class ModelArenaProperties {

    private final Cors cors = new Cors();
    private final Cache cache = new Cache();
    private final Async async = new Async();
    private final WebClient webclient = new WebClient();

    @Getter
    @Setter
    public static class Cors {
        private String allowedOrigins = "http://localhost:5173";
    }

    @Getter
    @Setter
    public static class Cache {
        private int analyticsTtlMinutes = 5;
    }

    @Getter
    @Setter
    public static class Async {
        private int corePoolSize = 4;
        private int maxPoolSize = 8;
        private int queueCapacity = 100;
    }

    @Getter
    @Setter
    public static class WebClient {
        private int connectTimeoutMs = 5000;
        private int readTimeoutMs = 30000;
    }
}
