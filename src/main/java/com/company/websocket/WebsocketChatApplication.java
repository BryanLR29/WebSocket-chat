package com.company.websocket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.company")
public class WebsocketChatApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebsocketChatApplication.class, args);
    }
}