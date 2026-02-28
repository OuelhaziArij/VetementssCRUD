package com.arij.vetements.entities;
import java.util.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Vetement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVetement;
    private String nom;
    private Double prix;
    private String email;
    private Date dateCreation;

    @ManyToOne
    private Collection collection;

    public Vetement() {
        super();
    }

    public Vetement(String nom, Double prix, String email, Date dateCreation) {
        this.nom = nom;
        this.prix = prix;
        this.email = email;
        this.dateCreation = dateCreation;
    }


    public Vetement(String nom, Double prix, String email, Date dateCreation, Long idCol) {
        this.nom = nom;
        this.prix = prix;
        this.email = email;
        this.dateCreation = dateCreation;
        this.collection = new Collection();
        this.collection.setIdCol(idCol);
    }
    
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Long getIdVetement() { return idVetement; }
    public void setIdVetement(Long idVetement) { this.idVetement = idVetement; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }

    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }

    public Collection getCollection() { return collection; }
    public void setCollection(Collection collection) { this.collection = collection; }

    @Override
    public String toString() {
        return "Vetement [idVetement=" + idVetement + ", nom=" + nom + ", prix=" + prix + 
               ", email=" + email + ", dateCreation=" + dateCreation + 
               ", collection=" + (collection != null ? collection.getIdCol() : "null") + "]";
    }
}