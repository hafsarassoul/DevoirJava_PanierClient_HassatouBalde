package com.example.panierclient.Repository;

import com.example.panierclient.Model.Produit;

import java.util.List;

public interface Iproduit extends GenericDAO<Produit>{
    List<Produit> getProduitByLignePanier();
}
