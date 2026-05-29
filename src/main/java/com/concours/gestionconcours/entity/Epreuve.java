package com.concours.gestionconcours.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "epreuves")
public class Epreuve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomMatiere;

    private int coefficient;

    @ManyToOne
    @JoinColumn(name = "concours_id", nullable = false)
    private Concours concours;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomMatiere() { return nomMatiere; }
    public void setNomMatiere(String nomMatiere) { this.nomMatiere = nomMatiere; }
    public int getCoefficient() { return coefficient; }
    public void setCoefficient(int coefficient) { this.coefficient = coefficient; }
    public Concours getConcours() { return concours; }
    public void setConcours(Concours concours) { this.concours = concours; }
}
