package com.example.GateWay;

import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

/**
 * Application principale de la API Gateway
 * Microservice qui agit comme point d'entrée unique pour tous les appels API
 * Effectue le routage dynamique vers les microservices découverts via Eureka
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GateWayApplication {

	/**
	 * Configure le routage dynamique basé sur la découverte de services Eureka
	 * Les routes sont mises à jour automatiquement lorsque des services se connectent/déconnectent
	 */
	@Bean
	DiscoveryClientRouteDefinitionLocator routesDynamique(
			ReactiveDiscoveryClient rdc, DiscoveryLocatorProperties dlp) {
		return new DiscoveryClientRouteDefinitionLocator(rdc, dlp);
	}

	/**
	 * Configure les routes statiques de la gateway
	 * Mappe les chemins d'accès vers les services appropriés
	 */
	@Bean
	RouteLocator routes(RouteLocatorBuilder builder) {
		return builder.routes()
			// Route pour accéder au service Client via /clients/**
			.route(r -> r.path("/clients/**").uri("lb://SERVICE-CLIENT"))
			// Route pour accéder au service Voiture via /voitures/**
			.route(r -> r.path("/voitures/**").uri("lb://SERVICE-VOITURE"))
			.build();
	}

	public static void main(String[] args) {
		SpringApplication.run(GateWayApplication.class, args);
	}

}
