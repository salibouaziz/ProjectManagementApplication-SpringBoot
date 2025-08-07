package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bean.EvenementBean;
import com.example.demo.bean.OutilBean;
import com.example.demo.bean.PublicationBean;
import com.example.demo.dao.MemberRepository;
import com.example.demo.entities.EnseignantChercheur;
import com.example.demo.entities.Etudiant;
import com.example.demo.entities.Member;
import com.example.demo.entities.Membre_Event_Id;
import com.example.demo.entities.Membre_Outil_Id;
import com.example.demo.entities.Membre_Pub_Id;
import com.example.demo.service.IMemberService;

import lombok.AllArgsConstructor;



@RestController
@AllArgsConstructor

 public class MemberRestController {


	IMemberService memberService;
	
	@RequestMapping(value="/membres", method=RequestMethod.GET)
	public List<Member> findMembres (){
	return memberService.findAll();
	}
	@GetMapping(value="/membres/{id}")
	public Member findOneMemberById(@PathVariable Long id){
	return memberService.findMember(id);
	}
	@GetMapping(value="/membres/search/cin")
	public Member findOneMemberByCin(@RequestParam String cin)
	{
	return memberService.findByCin(cin);
	}
	
	@GetMapping(value="/membres/search/email")
	public Member findOneMemberByEmail(@RequestParam String email){
	return memberService.findByEmail(email);
}
	  @GetMapping("/etudiant")
	    public List<Etudiant> findAllStudent(){
	        return memberService.findAllStudent();
	    }
	  @GetMapping("/enseignant")
	  public List<EnseignantChercheur>findAllTeachers(){
		  return memberService.findAllTeachers();
	  }

	@PostMapping(value="/membres/enseignant")
	public Member addMembre(@RequestBody EnseignantChercheur m)
	{
	return memberService.addMember(m);
	}
	@PostMapping(value="/membres/etudiant")
	public Member addMembre(@RequestBody Etudiant e)
	{
	return memberService.addMember(e);
	}
	@DeleteMapping(value="/membres/{id}")
	public void deleteMembre(@PathVariable Long id)
	{

	memberService.deleteMember(id);

	}
	@PutMapping(value="/membres/etudiant/{id}")
	public Member updatemembre(@PathVariable Long id, @RequestBody Etudiant p)
	{

	p.setId(id);
	return memberService.updateMember(p);

	}
	@PutMapping(value="/membres/enseignant/{id}")
	public Member updateMembre(@PathVariable Long id, @RequestBody EnseignantChercheur p)
	{

	p.setId(id);
	return memberService.updateMember(p);

	}

	 @PostMapping("/affect-etudiant")
	    public void affectEtudiantToEnseignant(@RequestParam Long idEtudiant, @RequestParam Long idEncadrant) {
	        // Call the service method to affect the student to the teacher
	        memberService.affect_etudianttoEnseingnant(idEtudiant, idEncadrant);
	    }
	  @PostMapping("/evenement")
	    public void affecterEvenement(@RequestBody Membre_Event_Id membreEventId){
		  memberService.affecterParticipantToEvent(membreEventId.getParticipant_id(), membreEventId.getEvent_id());
	    }
	  @PostMapping("/publication")
	    public void affecterPublication(@RequestBody Membre_Pub_Id membrePubId){
		  memberService.affecterauteurTopublication(membrePubId.getAuteur_id(), membrePubId.getPublication_id());
	    }
	   @PostMapping("/outil")
	    public void affecterOutil(@RequestBody Membre_Outil_Id membreOutilId){
	        memberService.affecterMembretToOutil(membreOutilId.getMembre_id(), membreOutilId.getOutil_id());
	    }
	   
	   @GetMapping(value = "/membres/{id}/outils")
	   public List<OutilBean> findOutilsByMemberId(@PathVariable Long id) {
	       return memberService.findOutilParMembre(id);
	   }
	   @GetMapping("/{idauteur}/publications")
	    public List<PublicationBean> getPublicationsByAuthor(@PathVariable Long idauteur) {
	        // Call the service method to get publications for the given author
	        return memberService.findPublicationparauteur(idauteur);
	    }
	   @GetMapping("/{idauteur}/event")
	    public List<EvenementBean> findEventParParticipantbyid(@PathVariable Long idauteur) {
	        // Call the service method to get publications for the given author
	        return memberService.findEventParParticipant(idauteur);
	    }
	   @GetMapping("/fullmember/{id}")
	    public Member findAFullMember(@PathVariable(name="id") Long id)
	    {
	        Member mbr=memberService.findMember(id);
	        mbr.setPubs(memberService.findPublicationparauteur(id));
	        mbr.setEvents(memberService.findEventParParticipant(id));
	        mbr.setOutils(memberService.findOutilParMembre(id));


	        return mbr;
	    }
	   @GetMapping("/students-by-encadrant/{id}")
	    public List<Etudiant> getStudentsByEncadrant(@PathVariable(name="id") Long id) {
	        // Assuming you fetch the EnseignantChercheur from the database by the provided ID
	        EnseignantChercheur encadrant = (EnseignantChercheur) findOneMemberById(id);
	        
	        // Call the service method to find students by encadrant
	        return memberService.findByEncadrant(encadrant);
	    }
}