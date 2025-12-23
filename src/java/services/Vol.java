package services;

import java.util.Date;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Vol {
    private int id;
    private String destination;
    private Date dateDepart;
    private double prix;
    private int placesDisponibles;

    public Vol() {
    }

    public Vol(int id, String destination, Date dateDepart, double prix, int placesDisponibles) {
        this.id = id;
        this.destination = destination;
        this.dateDepart = dateDepart;
        this.prix = prix;
        this.placesDisponibles = placesDisponibles;
    }

    // Getters et setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getDateDepart() {
        return dateDepart;
    }

    public void setDateDepart(Date dateDepart) {
        this.dateDepart = dateDepart;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getPlacesDisponibles() {
        return placesDisponibles;
    }

    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }
}