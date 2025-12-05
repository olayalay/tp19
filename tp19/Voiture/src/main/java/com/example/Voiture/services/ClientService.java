package com.example.Voiture.services;

import com.example.Voiture.models.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Service Feign Client pour communiquer avec le service Client
 * Permet au service Voiture de récupérer les informations des clients
 * via un appel REST au service Client enregistré sous le nom "SERVICE-CLIENT"
 */
@FeignClient(name="SERVICE-CLIENT")
public interface ClientService {
    /**
     * Récupère les informations d'un client par son identifiant
     * @param id L'identifiant du client
     * @return L'objet Client correspondant
     */
    @GetMapping(path="/clients/{id}")
    Client clientById(@PathVariable Long id);
}
