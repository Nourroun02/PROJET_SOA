package services;

import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Chambre {
    private int id;
    private String nomHotel;
    private String ville;
    private double prixNuit;
    private boolean estDisponible;

    // Constructeur par défaut (obligatoire pour JAXB)
    public Chambre() {
    }

    public Chambre(int id, String nomHotel, String ville, double prixNuit, boolean estDisponible) {
        this.id = id;
        this.nomHotel = nomHotel;
        this.ville = ville;
        this.prixNuit = prixNuit;
        this.estDisponible = estDisponible;
    }

    // Getters et setters (obligatoires pour JAXB)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomHotel() {
        return nomHotel;
    }

    public void setNomHotel(String nomHotel) {
        this.nomHotel = nomHotel;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public double getPrixNuit() {
        return prixNuit;
    }

    public void setPrixNuit(double prixNuit) {
        this.prixNuit = prixNuit;
    }

    public boolean isEstDisponible() {
        return estDisponible;
    }

    public void setEstDisponible(boolean estDisponible) {
        this.estDisponible = estDisponible;
    }
}