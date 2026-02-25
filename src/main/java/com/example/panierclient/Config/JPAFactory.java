package com.example.panierclient.Config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JPAFactory {
    private static EntityManagerFactory emf;
    private JPAFactory(){}
    public static EntityManagerFactory getEmf(){
        if(emf==null) emf = Persistence.createEntityManagerFactory("panierClient");
        return emf;
    }
    public static EntityManager getManager(){

        return getEmf().createEntityManager();
    }
}
