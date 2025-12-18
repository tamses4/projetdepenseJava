package com.depgest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.depgest.modele.Categorie;
import com.depgest.modele.Utilisateur;
import com.depgest.modele.depense;


@Service
public interface IService {

	int enregistreruser(Utilisateur utilisateur);
	int enregistrerCat(Categorie cat);
	List<Utilisateur> listeUser();
	void supprimerUtilisateur(int id);
	void supprimerDep(int id);
	int modifier(String montant);
	Utilisateur chercherUser(int id);
	int ajouterDep(depense depense);
	List<depense> depParUser();
	Categorie cherchercat(int id);
	List<Categorie> listcat();
	 Categorie chercherCatParNom(String nom);
	void modifierUtilisateur(Utilisateur utilisateur);
	void updateUtilisateur(Utilisateur utilisateur);
	Utilisateur modifierUser(int id, String nom, String email);
	Categorie modifierCat(int id, String nom, String description);
	void updatedep(depense Depense);
	depense chercherdep(int id);
	depense modifierDep(int id, String nom, String date, String description, double montant);
	Categorie chercherCat(int id);
	void updateCat(Categorie categorie);
	void modifiercat(Categorie categorie);
	void supprimerCat(int id);
	boolean verifierUser(String nom, String email, String password);
	boolean verifierAdmin(String nom, String email, String password);
	boolean verifierUtilisateur(String nom, String password);
	void ajouterDepense(depense depense);
	Utilisateur trouverUtilisateurParNomEtPassword(String nom, String password);
	List<depense> trouverDepensesParUtilisateur(Integer idUtilisateur);
	List<String> getAllCategories();
	void enregistrerDepense(depense depense);
	void modifierDepense(depense depense);
	List<depense> getDepensesByUserId(int userId);
	
}
