package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dao.PublicationRepository;
import com.example.demo.entities.Publication;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PublicationService implements IPublicationService {
	 PublicationRepository publicationRepository;
	
	 @Override
	    public Publication addPublication(Publication p) {
	        publicationRepository.save(p);
	        return p;
	    }

	    @Override
	    public void deletePublication(Long id) {
	        publicationRepository.deleteById(id);
	    }

	    @Override
	    public Publication updatePublication(Publication p) {
	        return publicationRepository.saveAndFlush(p);
	    }

	    @Override
	    public Publication findPublication(Long id) {
	    	Publication p=publicationRepository.findById(id).get();
	        return p;
	    }

	    @Override
	    public List<Publication> findAll() {
	        return publicationRepository.findAll();
	    }

}
