package com.dhbw.people.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Bestellposition")
public class Bestellposition {

    @Id
    @GeneratedValue
    @Column(name = "bestellposition_id")
    public Long id;

    @Column(name = "menge")
    public int menge;

    @ManyToOne
    @JoinColumn(name = "artikel_id")
    public Artikel artikel;

    @ManyToOne
    @JoinColumn(name = "bestellung_id")
    public Bestellung bestellung;
}