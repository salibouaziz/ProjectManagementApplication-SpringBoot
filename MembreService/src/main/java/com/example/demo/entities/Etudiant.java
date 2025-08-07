package com.example.demo.entities;

import java.util.Date;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor


 @DiscriminatorValue("etd")
public class Etudiant extends Member{ 
	@NonNull
	@Temporal(TemporalType.DATE)
	private Date dateInscription;
	@NonNull
	private String diplome;
	@NonNull
	private String sujet;
	@ManyToOne
	private EnseignantChercheur encadrant;
	@Builder
	public Etudiant( String cin, String nom, String prenom, Date dateNaissance,String cv,String email, String password, Date dateInscription, String diplome, EnseignantChercheur encadrant,String sujet) {
	super( cin, nom, prenom, dateNaissance ,cv, email, password);
	this.dateInscription = dateInscription;
	this.diplome = diplome;
	this.encadrant = encadrant;
	this.sujet=sujet;	}

	 @Override
	    public String toString() {
	        return "Etudiant{" +
	                "cin='" + getCin() + '\'' +
	                ", nom='" + getNom() + '\'' +
	                ", prenom='" + getPrenom() + '\'' +
	                ", dateNaissance=" + getDateNaissance() +
	                ", cv='" + getCv() + '\'' +
	                ", email='" + getEmail() + '\'' +
	                ", password='" + getPassword() + '\'' +
	                ", dateInscription=" + dateInscription +
	                ", diplome='" + diplome + '\'' +
	                ", sujet='" + sujet + '\'' +
	                ", encadrant=" + (encadrant != null ? encadrant.getNom() + " " + encadrant.getPrenom() : "null") +
	                '}';
	    }
	
	
}
