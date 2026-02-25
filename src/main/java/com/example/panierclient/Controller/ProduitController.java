package com.example.panierclient.Controller;

import com.example.panierclient.Model.Produit;
import com.example.panierclient.Repository.Implement.ProduitDAOImplement;
import com.example.panierclient.Repository.Iproduit;
import com.example.panierclient.Service.ProduitService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.util.List;

public class ProduitController {
    @FXML
    private TextField lib;
    private final ProduitService categorieService = new ProduitService(new Iproduit() {
        @Override
        public List<Produit> getProduitByLignePanier() {
            return List.of();
        }

        @Override
        public List<Produit> getAll() {
            return List.of();
        }
    });



    @FXML
    protected void addProduit(){
        Produit p = new Produit();
//        p.setLibelle(lib.getText());
//        p.setquantite(qte.);
//        p.setPrixUn();

        ProduitService.add(p);
    }


}
