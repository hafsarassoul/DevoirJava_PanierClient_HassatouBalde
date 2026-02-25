package com.example.panierclient.Model;

import lombok.Data;

import javax.persistence.*;

@Data
@Entity
public class LignePanier {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToOne
    @JoinColumn(name = "id_Prod")
    private Produit produit;
    private int quantite;
    @OneToOne
    @JoinColumn(name = "id_Panier")
    private Panier panier;
}
