package com.dhbw.people.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Artikelgruppe")
public class Artikelgruppe {

    @Id
    @GeneratedValue
    @Column(name = "artikelgruppe_id")
    public Long id;

    @Column(name = "bezeichnung")
    public String bezeichnung;



}
