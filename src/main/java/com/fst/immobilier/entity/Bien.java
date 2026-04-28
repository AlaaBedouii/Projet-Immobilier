package com.fst.immobilier.entity;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Bien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String ville;
    private double prix;
    private double surface;
    private int nbPieces;

    @Enumerated(EnumType.STRING)
    private StatutBien statut;
    
    @OneToMany(mappedBy = "bien", cascade = CascadeType.ALL)
    private List<PhotoBien> photos = new ArrayList<>();

    public List<PhotoBien> getPhotos() {
        return photos;
    }

    public void setPhotos(List<PhotoBien> photos) {
        this.photos = photos;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public double getSurface() { return surface; }
    public void setSurface(double surface) { this.surface = surface; }

    public int getNbPieces() { return nbPieces; }
    public void setNbPieces(int nbPieces) { this.nbPieces = nbPieces; }

    public StatutBien getStatut() { return statut; }
    public void setStatut(StatutBien statut) { this.statut = statut; }

    
    
}
