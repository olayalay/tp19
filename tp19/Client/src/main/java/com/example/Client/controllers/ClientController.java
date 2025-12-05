package com.example.Client.controllers;

import com.example.Client.entities.Client;
import com.example.Client.repositories.ClientRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients
 * Fournit les endpoints pour accéder aux données des clients
 */
@RestController
public class ClientController {
    // Injection du repository pour accéder à la base de données
    @Autowired
    ClientRepository clientRepository;

    /**
     * Récupère la liste complète de tous les clients
     * @return Liste de tous les clients
     */
    @GetMapping("/clients")
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Récupère un client spécifique par son identifiant
     * @param id L'identifiant du client à récupérer
     * @return Le client correspondant à l'ID
     * @throws Exception Si le client n'existe pas
     */
    @GetMapping("/client/{id}")
    public Client findById(@PathVariable Long id) throws Exception {
        return clientRepository.findById(id)
            .orElseThrow(() -> new Exception("Client non trouvé"));
    }
}