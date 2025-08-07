package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Evenement;
import com.example.demo.service.IEvenementService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class EvenementRestController {
	 IEvenementService evenementService;

	    @RequestMapping(value = "/evenements", method = RequestMethod.GET)
	    public List<Evenement> findEvenements() {
	        return evenementService.findAll();
	    }

	    @GetMapping("/evenement/{id}")
	    public Evenement findEvenement(@PathVariable Long id) {
	        return evenementService.findEvenement(id);
	    }

	    @PostMapping(value = "/evenements")
	    public Evenement addEvenement(@RequestBody Evenement evenement) {
	        return evenementService.addEvenement(evenement);
	    }

	    @DeleteMapping("/evenement/{id}")
	    public void deleteEvenement(@PathVariable Long id) {
	        evenementService.deleteEvenement(id);
	    }

	    @PutMapping("/evenement/update")
	    public Evenement updateEvenement(@RequestBody Evenement evenement) {
	        return evenementService.updateEvenement(evenement);
	    }
}
