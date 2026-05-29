package com.concours.gestionconcours.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resultats")
public class Resultat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "candidat_id", nullable = false)
    private Candidat candidat;

    @ManyToOne
    @JoinColumn(name = "epreuve_id", nullable = false)
    private Epreuve epreuve;

    private double note;

    private String statutResultat;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Candidat getCandidat() { return candidat; }
    public void setCandidat(Candidat candidat) { this.candidat = candidat; }
    public Epreuve getEpreuve() { return epreuve; }
    public void setEpreuve(Epreuve epreuve) { this.epreuve = epreuve; }
    public double getNote() { return note; }
    public void setNote(double note) { this.note = note; }
    public String getStatutResultat() { return statutResultat; }
    public void setStatutResultat(String statutResultat) { this.statutResultat = statutResultat; }
}
