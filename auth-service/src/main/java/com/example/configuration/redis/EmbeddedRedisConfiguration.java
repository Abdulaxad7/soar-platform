package com.example.configuration.redis;

/*
@Configuration
public class EmbeddedRedisConfiguration {

    private RedisServer redisServer;

    @Value("${spring.data.redis.port}")
    private int redisPort;

    @Value("${spring.data.redis.host}")
    private String redisHost;

    @PostConstruct
    public void postConstruct() throws IOException {
        redisServer = new RedisServer(redisPort);
        redisServer.start();
    }

    @PreDestroy
    public void preDestroy() {
        if (redisServer != null) {
            redisServer.stop();
        }
    }
}
*/
