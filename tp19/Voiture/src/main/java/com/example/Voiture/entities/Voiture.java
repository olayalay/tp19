package com.example.Voiture.entities;

import com.example.Voiture.models.Client;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité Voiture représentant un véhicule dans le système
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Voiture {

    // Identifiant unique généré automatiquement
    @Id
    @GeneratedValue
    private Long id;
    
    // Marque du véhicule (ex: Toyota, Renault, Peugeot)
    private String marque;
    
    // Numéro d'immatriculation du véhicule
    private String matricule;
    
    // Modèle du véhicule
    private String model;
    
    // Identifiant du client propriétaire du véhicule
    private Long idClient;

    // Référence au client (objet complet récupéré du service Client)
    @Transient 
    @ManyToOne
    private Client client;
}
