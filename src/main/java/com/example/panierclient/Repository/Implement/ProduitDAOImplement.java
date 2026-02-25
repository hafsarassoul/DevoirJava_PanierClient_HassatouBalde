package com.example.panierclient.Repository.Implement;

import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.Iproduit;

import java.util.List;
public class ProduitDAOImplement extends GenericDAOImplement<Produit> implements Iproduit {

    public ProduitDAOImplement(Class<Produit> type) {
        super(type);
    }

    @Override
    public List<Produit> getProduitByLignePanier() {
        return List.of();
    }
}
