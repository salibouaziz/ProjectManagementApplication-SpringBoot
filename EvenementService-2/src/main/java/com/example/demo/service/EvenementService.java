package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dao.EvenementRepository;
import com.example.demo.entities.Evenement;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class EvenementService implements IEvenementService{
	
	
	 EvenementRepository evenementRepository;
	 @Override
	    public Evenement addEvenement(Evenement e) {
	        evenementRepository.save(e);
	        return e;
	    }

	    @Override
	    public void deleteEvenement(Long id) {
	        evenementRepository.deleteById(id);
	    }

	    @Override
	    public Evenement updateEvenement(Evenement e) {
	        return evenementRepository.saveAndFlush(e);
	    }

	    @Override
	    public Evenement findEvenement(Long id) {
	        return evenementRepository.findById(id).orElse(null);
	    }

	    @Override
	    public List<Evenement> findAll() {
	        return evenementRepository.findAll();
	    }
}
