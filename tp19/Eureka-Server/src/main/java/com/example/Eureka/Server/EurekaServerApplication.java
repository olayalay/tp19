package com.example.Eureka.Server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Application principale du Serveur Eureka
 * Service de découverte qui permet à tous les microservices de s'enregistrer
 * et de se découvrir mutuellement dynamiquement
 * 
 * La console Eureka est accessible à : http://localhost:8761/eureka/web
 */
@EnableEurekaServer
@SpringBootApplication
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
