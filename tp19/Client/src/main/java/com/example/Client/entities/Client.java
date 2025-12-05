package com.example.Client.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité Client représentant un client dans le système
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {
    // Identifiant unique généré automatiquement
    @Id
    @GeneratedValue
    private Long id;
    
    // Nom complet du client
    private String nom;
    
    // Âge du client
    private Float age;
}