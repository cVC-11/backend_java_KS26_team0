package com.dhbw.people.entity;

import jakarta.persistence.*;

@Entity
@Table (name = "Artikel")
public class Artikel {
    @Id
    @GeneratedValue
    @Column(name = "artikel_id")

    public Long id;

    @Column(name = "name")
    public String name;

    @Column(name = "preis")
    public double preis;

    //Viele Zeilen der Tabelle B gehören zu einer Zeile in Tabelle A
    @ManyToOne
    //Diese Spalte ist der Fremdschlüssel zur anderen Tabelle
    @JoinColumn(name = "artikelgruppe_id")
    public Artikelgruppe artikelgruppe;


}
