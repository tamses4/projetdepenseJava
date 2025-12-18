package com.depgest.modele;





import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity

public class Utilisateur {
	public Utilisateur() {}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}


	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String nom;
	private String email;
	private String password;
	
	
	public Utilisateur(String nom, String email, String password) {
		super();
		this.nom=nom;
		this.password=password;
		
		this.email=email;
	}

}
