package com.example.panierclient.Repository.Implement;

import com.example.panierclient.Model.Panier;
import com.example.panierclient.Repository.IPanier;

public class PanierDAOImplement extends GenericDAOImplement implements IPanier {
    public PanierDAOImplement() {
        super(Panier.class);
    }

    @Override
    public void save(Panier entite) {

    }
}
