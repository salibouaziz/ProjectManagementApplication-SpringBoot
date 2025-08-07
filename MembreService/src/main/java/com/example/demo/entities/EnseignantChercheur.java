package com.example.demo.entities;

import java.util.Date;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor


 @DiscriminatorValue("ens")
public class EnseignantChercheur extends Member{
	@NonNull
	private String grade;
	@NonNull
	private String etablissement;
	
	
	@Builder
	public EnseignantChercheur( String cin, String nom, String prenom, Date dateNaissance,String cv,String email, String password,String grade, String etablissement) {
		super( cin, nom, prenom, dateNaissance ,cv, email, password);
		this.grade = grade;
		this.etablissement= etablissement;
		}
	 @Override
	    public String toString() {
	        return "EnseignantChercheur{" +
	                "cin='" + getCin() + '\'' +
	                ", nom='" + getNom() + '\'' +
	                ", prenom='" + getPrenom() + '\'' +
	                ", dateNaissance=" + getDateNaissance() +
	                ", cv='" + getCv() + '\'' +
	                ", email='" + getEmail() + '\'' +
	                ", password='" + getPassword() + '\'' +
	                ", grade='" + grade + '\'' +
	                ", etablissement='" + etablissement + '\'' +
	                '}';
	    }
	
}
