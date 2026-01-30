package com.dhbw.people.repository;

import com.dhbw.people.entity.Bestellposition;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BestellpositionRepository implements PanacheRepository<Bestellposition> {

    public Bestellposition findByArtikelId(Long artikelId) {
        return find("artikel.id", artikelId).firstResult();
    }

    public Bestellposition findByBestellungId(Long bestellungId) {
        return find("bestellung.id", bestellungId).firstResult();
    }
}

