package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.bean.EvenementBean;
import com.example.demo.bean.OutilBean;
import com.example.demo.bean.PublicationBean;
import com.example.demo.dao.EnseignantChercheurRepository;
import com.example.demo.dao.EtudiantRepository;
import com.example.demo.dao.MemberRepository;
import com.example.demo.dao.MembrePubRepository;
import com.example.demo.dao.Membre_EvenementRepository;
import com.example.demo.dao.Membre_OutilRepository;
import com.example.demo.entities.EnseignantChercheur;
import com.example.demo.entities.Etudiant;
import com.example.demo.entities.Member;
import com.example.demo.entities.Membre_Evenement;
import com.example.demo.entities.Membre_Event_Id;
import com.example.demo.entities.Membre_Outil;
import com.example.demo.entities.Membre_Outil_Id;
import com.example.demo.entities.Membre_Pub_Id;
import com.example.demo.entities.Membre_Publication;
import com.example.demo.proxy.EvenementProxyService;
import com.example.demo.proxy.OutilProxyService;
import com.example.demo.proxy.PublicationProxyService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MemberService implements IMemberService {

	MemberRepository memberRepository;
	EtudiantRepository etudiantRepository;
	EnseignantChercheurRepository enseignantChercheurRepository;
	MembrePubRepository membrepubrepository;
	PublicationProxyService proxy;
	EvenementProxyService proxyEvent;
	Membre_EvenementRepository membre_EvenementRepository;
	Membre_OutilRepository membre_OutilRepository;
	OutilProxyService proxyOutil;

	@Override
	public Member addMember(Member m) {
		// TODO Auto-generated method stub
		memberRepository.save(m);
		return m;
	}

	@Override
	public void deleteMember(Long id) {
		// TODO Auto-generated method stub
		memberRepository.deleteById(id);
	}

	@Override
	public Member updateMember(Member p) {
		return memberRepository.saveAndFlush(p);
	}

	@Override
	public Member findMember(Long id) {
		// TODO Auto-generated method stub
		Member m = (Member) memberRepository.findById(id).get();
		return m;
	}

	@Override
	public List<Member> findAll() {
		// TODO Auto-generated method stub
		return memberRepository.findAll();
	}

	@Override
	public Member findByCin(String cin) {
		// TODO Auto-generated method stub
		return memberRepository.findByCin(cin);
	}

	@Override
	public Member findByEmail(String email) {
		// TODO Auto-generated method stub
		return memberRepository.findByEmail(email);
	}

	@Override
	public List<Member> findByNom(String nom) {
		// TODO Auto-generated method stub
		return memberRepository.findByNom(nom);
	}

	@Override
	public List<Etudiant> findByDiplome(String diplome) {
		// TODO Auto-generated method stub
		return etudiantRepository.findByDiplome(diplome);
	}

	@Override
	public List<EnseignantChercheur> findByGrade(String grade) {
		// TODO Auto-generated method stub
		return enseignantChercheurRepository.findByGrade(grade);
	}

	@Override
	public List<EnseignantChercheur> findByEtablissement(String etablissement) {
		// TODO Auto-generated method stub
		return enseignantChercheurRepository.findByEtablissement(etablissement);
	}

	@Override
	public void affect_etudianttoEnseingnant(Long idEtudiant, Long idEncadrant) {
		Etudiant etd = etudiantRepository.findById(idEtudiant).get();
		EnseignantChercheur ens = enseignantChercheurRepository.findById(idEncadrant).get();
		etd.setEncadrant(ens);
		memberRepository.save(etd);
	}

	// TODO Auto-generated method stub
	public List<Etudiant> findByEncadrant(EnseignantChercheur encadrant) {
		// TODO Auto-generated method stub
		return etudiantRepository.findByEncadrant(encadrant);
	}

	public void affecterauteurTopublication(Long idauteur, Long idpub) {
		Member mbr = memberRepository.findById(idauteur).get();
		Membre_Publication mbs = new Membre_Publication();
		mbs.setAuteur(mbr);
		mbs.setId(new Membre_Pub_Id(idpub, idauteur));
		membrepubrepository.save(mbs);
	}



	@Override
	public List<Etudiant> findAllStudent() {
		return etudiantRepository.findAll();
	}

	@Override
	public void affecterParticipantToEvent(Long idparticipant, Long idevent) {
		Member mbr = (Member) memberRepository.findById(idparticipant).get();
		Membre_Evenement mbs = new Membre_Evenement();
		mbs.setParticipant(mbr);
		mbs.setId(new Membre_Event_Id(idevent, idparticipant));
		membre_EvenementRepository.save(mbs);

	}

	

	@Override
	public void affecterMembretToOutil(Long idmembre, Long idoutil) {
		Member mbr = (Member) memberRepository.findById(idmembre).get();
		Membre_Outil mbs = new Membre_Outil();
		mbs.setMembre(mbr);
		mbs.setId(new Membre_Outil_Id(idoutil, idmembre));
		membre_OutilRepository.save(mbs);

	}



	@Override
	public List<EnseignantChercheur> findAllTeachers() {
		// TODO Auto-generated method stub
		return enseignantChercheurRepository.findAll();
	}

	@Override
	public List<OutilBean> findOutilParMembre(Long idmembre) {
	    // Find the member by ID
	    Member member = memberRepository.findById(idmembre).orElse(null);

	    // If member is not found, return an empty list
	    if (member == null) {
	        return new ArrayList<>();
	    }

	    // Find all Membre_Outil entries associated with the member
	    List<Membre_Outil> membreOutilList = membre_OutilRepository.findByMembre(member);

	    // Initialize an empty list to hold the OutilBeans
	    List<OutilBean> outils = new ArrayList<>();

	    // Loop through each Membre_Outil and fetch the associated OutilBean using OutilProxyService
	    for (Membre_Outil membreOutil : membreOutilList) {
	        Long outilId = membreOutil.getId().getOutil_id(); // Extract the outil ID
	        OutilBean outil = proxyOutil.findOutilById(outilId); // Fetch the OutilBean
	        if (outil != null) {
	            outils.add(outil); // Add the OutilBean to the list
	        }
	    }

	    // Return the list of OutilBeans
	    return outils;
	}

	@Override
	public List<PublicationBean> findPublicationparauteur(Long idauteur) {
	    // Find the author (Member) by ID
	    Member auteur = memberRepository.findById(idauteur).orElse(null);

	    // If the author is not found, return an empty list
	    if (auteur == null) {
	        return new ArrayList<>();
	    }

	    // Fetch all Membre_Publication entries related to the author
	    List<Membre_Publication> membrePublicationList = membrepubrepository.findByAuteur(auteur);

	    // Initialize an empty list to hold the PublicationBeans
	    List<PublicationBean> publications = new ArrayList<>();

	    // Loop through each Membre_Publication and fetch the associated PublicationBean using PublicationProxyService
	    for (Membre_Publication membrePublication : membrePublicationList) {
	        Long publicationId = membrePublication.getId().getPublication_id(); // Extract the publication ID
	        PublicationBean publication = proxy.findPublicationById(publicationId); // Fetch the PublicationBean
	        if (publication != null) {
	            publications.add(publication); // Add the PublicationBean to the list
	        }
	    }

	    // Return the list of PublicationBeans
	    return publications;
	}


	@Override
	public List<EvenementBean> findEventParParticipant(Long idparticipant) {
	    // Find the member by ID (participant)
	    Member member = memberRepository.findById(idparticipant).orElse(null);

	    // If member is not found, return an empty list
	    if (member == null) {
	        return new ArrayList<>();
	    }

	    // Fetch all Membre_Evenement entries related to the participant
	    List<Membre_Evenement> membreEvenementList = membre_EvenementRepository.findByParticipant(member);

	    // Initialize an empty list to hold the EvenementBeans
	    List<EvenementBean> evenements = new ArrayList<>();

	    // Loop through each Membre_Evenement and fetch the associated EvenementBean using EvenementProxyService
	    for (Membre_Evenement membreEvenement : membreEvenementList) {
	        Long eventId = membreEvenement.getId().getEvent_id(); // Extract the event ID
	        EvenementBean evenement = proxyEvent.findEvenementById(eventId); // Fetch the EvenementBean
	        if (evenement != null) {
	            evenements.add(evenement); // Add the EvenementBean to the list
	        }
	    }

	    // Return the list of EvenementBeans
	    return evenements;
	}


}
