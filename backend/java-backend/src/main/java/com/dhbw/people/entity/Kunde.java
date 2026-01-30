package com.dhbw.people.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Kunde")
public class Kunde {
    @Id
    @GeneratedValue
    @Column(name = "kunde_id")

    public Long id;

    @Column(name = "name")
    public String name;

    @Column(name = "email")
    public String email;

}
