package com.example.demo.bean;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NonNull;
@Data
public class EvenementBean {
	  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    Long id ;

	 
	  @NonNull
	    private Date dateDebut;
	    @NonNull
	    private Date dateFin;
	    @NonNull
	    private String titre;
	    @NonNull
	    private String lieu;
}
