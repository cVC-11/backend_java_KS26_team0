package com.dhbw.people.entity;

import jakarta.persistence.*;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "people")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler", "persistentClass"}, ignoreUnknown = true)
/**
 * Doc
 */

// test

public class Person extends PanacheEntityBase {
    
    @Id
    @Column(name = "id")
    public Long id;
    
    @Column(name = "first_name")
    public String firstName;
    
    @Column(name = "last_name")
    public String lastName;
    
    @Column(name = "birthday")
    public String birthday;
    
    @Column(name = "town")
    public String town;
    
    @Column(name = "country")
    public String country;
    
    @Column(name = "married")
    public String married;
}

