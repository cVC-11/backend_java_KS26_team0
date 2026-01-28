package com.dhbw.people.repository;

import com.dhbw.people.entity.Person;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonRepository implements PanacheRepository<Person> {
    
    public Person findByFirstName(String firstName) {
        return find("firstName", firstName).firstResult();
    }
    
    public Person findByLastName(String lastName) {
        return find("lastName", lastName).firstResult();
    }
}

