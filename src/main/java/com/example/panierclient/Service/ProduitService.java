package com.example.panierclient.Service;

import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.Iproduit;

public class ProduitService {
    private static final Iproduit dao = null;

    public ProduitService(Iproduit dao) {

    }

    public static void add(Produit prod){
        dao.save(prod);
    }
}
