package com.wechat;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.nio.file.Files;
import java.nio.file.Path;

@EnableScheduling
@EnableConfigurationProperties
@SpringBootApplication
public class WechatBotApplication {

    public static void main(String[] args) {
        ensureRuntimeDirectories();
        SpringApplication.run(WechatBotApplication.class, args);
    }

    private static void ensureRuntimeDirectories() {
        try {
            Files.createDirectories(Path.of("db"));
            Files.createDirectories(Path.of("data"));
        } catch (Exception e) {
            throw new RuntimeException("Failed to create runtime directories", e);
        }
    }

}
