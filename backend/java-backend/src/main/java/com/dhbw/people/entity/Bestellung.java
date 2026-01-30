package com.dhbw.people.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Bestellung")
public class Bestellung {

    @Id
    @GeneratedValue
    @Column(name = "bestellung_id")
    public Long id;

    @ManyToOne
    @JoinColumn(name = "kunde_id")
    public Kunde kunde;
}
