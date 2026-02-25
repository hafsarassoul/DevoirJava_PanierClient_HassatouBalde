package com.example.panierclient.Repository;

import java.util.List;

public interface GenericDAO<E> {
    void save(E entite);
    void update(E entite);
    void delete(E entite);
    List<E> getAll();
}
