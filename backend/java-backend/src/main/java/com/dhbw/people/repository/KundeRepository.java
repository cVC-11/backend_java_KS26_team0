package com.dhbw.people.repository;
import com.dhbw.people.entity.Kunde;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class KundeRepository implements PanacheRepository<Kunde> {

    public Kunde findByName(String name) {
        return find("name", name).firstResult();
    }

    public Kunde findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
