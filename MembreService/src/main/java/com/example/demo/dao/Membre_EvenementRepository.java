package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Member;
import com.example.demo.entities.Membre_Evenement;
import com.example.demo.entities.Membre_Event_Id;

public interface Membre_EvenementRepository extends JpaRepository<Membre_Evenement, Membre_Event_Id> {
    List<Membre_Evenement> findByParticipant(Member participant);
}
