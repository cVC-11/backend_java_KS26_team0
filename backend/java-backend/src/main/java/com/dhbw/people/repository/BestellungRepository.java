package com.dhbw.people.repository;

import com.dhbw.people.entity.Bestellung;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BestellungRepository implements PanacheRepository<Bestellung> {

    public Bestellung findByKundeId(Long kundeId) {
        return find("kunde.id", kundeId).firstResult();
    }
}
