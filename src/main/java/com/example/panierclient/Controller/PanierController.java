package com.example.panierclient.Controller;

import com.example.panierclient.Model.Panier;
import com.example.panierclient.Repository.IPanier;
import com.example.panierclient.Service.PanierService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PanierController {
    @FXML
    private TextField nomC;
    //private final CategorieService categorieService = new CategorieService(new CategorieDAO());
    private IPanier iPanier = new IPanier() {
        @Override
        public void save(Panier entite) {

        }
    };
    private final PanierService panierService = new PanierService();


    @FXML
    protected void addCategorie(){
        Panier p = new Panier();
//        p.setnomComplet(nomC.getText());
//        panierService.addPanier(p);
    }
    public void addPanier(ActionEvent actionEvent) {
    }
}
