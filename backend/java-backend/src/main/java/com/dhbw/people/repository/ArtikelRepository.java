package com.dhbw.people.repository;

import com.dhbw.people.entity.Artikel;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ArtikelRepository implements PanacheRepository<Artikel> {

    public Artikel findByName(String name) {
        return find("name", name).firstResult();
    }
}

