package com.dhbw.people.repository;

import com.dhbw.people.entity.Artikelgruppe;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ArtikelgruppeRepository implements PanacheRepository<Artikelgruppe> {

    public Artikelgruppe findByBezeichnung(String bezeichnung) {
        return find("bezeichnung", bezeichnung).firstResult();
    }
}
