package com.arij.vetements.entities;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Vetement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idVetement;
    private String nomVetement;
    private Double prixVetement;
    private String email;
    private Date dateCreation;
    
    public Vetement() {
    	super();
        
    }
    
    public Vetement(String nomVetement, Double prixVetement,String email, Date dateCreation) {
        this.nomVetement = nomVetement;
        this.prixVetement = prixVetement;
        this.email=email;
        this.dateCreation = dateCreation;
    }
    
    public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getIdVetement() { return idVetement; }
    public void setIdVetement(Long idVetement) { this.idVetement = idVetement; }
    
    public String getNomVetement() { return nomVetement; }
    public void setNomVetement(String nomVetement) { this.nomVetement = nomVetement; }
    
    public Double getPrixVetement() { return prixVetement; }
    public void setPrixVetement(Double prixVetement) { this.prixVetement = prixVetement; }
    
    public Date getDateCreation() { return dateCreation; }
    public void setDateCreation(Date dateCreation) { this.dateCreation = dateCreation; }
    
    
    @Override
    public String toString() {
        return "Vetement [idVetement=" + idVetement + ", nomVetement=" + nomVetement + ", prixVetement=" + prixVetement + ", dateCreation=" + dateCreation + "]";
    }
}
