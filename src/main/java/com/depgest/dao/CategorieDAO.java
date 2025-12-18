package com.depgest.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.depgest.modele.Categorie;

public interface CategorieDAO extends JpaRepository<Categorie, Integer> {

	Categorie findByNom(String nom);

}
