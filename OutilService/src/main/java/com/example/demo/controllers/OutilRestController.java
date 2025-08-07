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

import com.example.demo.entities.Outil;
import com.example.demo.service.IOutilService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class OutilRestController {
	IOutilService outilService;
	
	@RequestMapping(value="/outils", method=RequestMethod.GET)
	public List<Outil> findOutils (){
	return outilService.findAll();
	}
	
	   @GetMapping("/outil/{id}")
	    public Outil findOutil(@PathVariable Long id) {
	        return outilService.findOutil(id);
	    }
	   
	   
	   @PostMapping(value="/outils")
	    public Outil addOutil(@RequestBody Outil outil) {
	        return outilService.addOutil(outil);
	    }

	
	    @DeleteMapping("/outil/{id}")
	    public void deleteOutil(@PathVariable Long id) {
	        outilService.deleteOutil(id);
	    }

	   
	    @PutMapping("/outil/update")
	    public Outil updateOutil(@RequestBody Outil outil) {
	        return outilService.updateOutil(outil);
	    }
}
