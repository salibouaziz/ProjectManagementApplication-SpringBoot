package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.EnseignantChercheur;
import com.example.demo.entities.Etudiant;
import com.example.demo.entities.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
	Member findByCin(String cin);
	List<Member>findByNomStartingWith(String caractere);
	Member findByEmail(String email);
	List<Member> findByNom(String nom);

}
