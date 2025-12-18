package com.depgest.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.depgest.modele.Utilisateur;
@Repository
public interface UtilisateurDAO extends JpaRepository<Utilisateur, Integer> {

	boolean existsByNomAndPasswordAndEmail(String nom, String password, String email);

}
