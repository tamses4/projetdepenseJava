package com.depgest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.depgest.modele.Categorie;
import com.depgest.modele.Utilisateur;
import com.depgest.modele.depense;
import com.depgest.service.IService;

import jakarta.servlet.http.HttpSession;




@Controller
public class HomeController {
	
	@Autowired
	private IService service;
	public HomeController() {}
	@GetMapping("/")
	public String home(Model model) {
		return "pages-error-404";
	}
	@GetMapping("/login")
	public String login(Model model) {
		return "login";
	}
	@GetMapping("/connection")
	public String connect(Model model) {
		return "connexion_site";
	}
	@GetMapping("/newdep")
	public String newdep(Model model) {
		return "newdep";
		
	}
	
	 @GetMapping("/depenses-info/{userId}")
	    public String afficherDepensesUtilisateur(@PathVariable("userId") int userId, Model model) {
	        // Récupérer les dépenses de l'utilisateur par son ID
	        List<depense> depenses = service.getDepensesByUserId(userId);
	        model.addAttribute("depenses", depenses);
	        return "admin/depenses-utilisateur"; // Nom de la vue qui affichera le tableau
	    }
	 @GetMapping("/modifierdep/{id}")
	    public String afficherFormulaireModification(@PathVariable("id") Integer id, Model model) {
	        depense depense = service.chercherdep(id);
	        if (depense != null) {
	            model.addAttribute("depense", depense);
	            List<String> categories = service.getAllCategories(); // Récupérer les catégories
	            model.addAttribute("categories", categories);// Passer l'objet depense au modèle
	            return "modifdep"; // Rediriger vers la page de modification de la dépense
	        }
	        return "redirect:/depense"; // Rediriger si la dépense n'existe pas
	    }

	    // Traite la modification de la dépense
	    @PostMapping("/modifierdep")
	    public String modifierDepense(@ModelAttribute("depense") depense depense, HttpSession session) {
	        service.modifierDepense(depense); // Appeler la méthode pour modifier la dépense
	        return "redirect:/depense"; // Rediriger vers la liste des dépenses après la modification
	    }
	    
	    
	@GetMapping("/mes-depenses")
    public String afficherDepensesUtilisateur(HttpSession session, Model model) {
        // Récupérer l'utilisateur connecté
        String nomUtilisateur = (String) session.getAttribute("loggedInUser");
        Integer idUtilisateur = (Integer) session.getAttribute("userId");

        if (nomUtilisateur == null || idUtilisateur == null) {
            return "redirect:/login"; // Rediriger vers la page de connexion si l'utilisateur n'est pas connecté
        }

        // Récupérer les dépenses de cet utilisateur
        List<depense> depenses = service.trouverDepensesParUtilisateur(idUtilisateur);

        // Ajouter les dépenses au modèle
        model.addAttribute("depenses", depenses);
        return "depuser"; // Nom du fichier HTML qui affiche le tableau
    }
	@GetMapping("/ajouter-depense")
	public String afficherFormulaireDepense(HttpSession session, Model model) {
	    // Vérifier si l'utilisateur est connecté
	    if (session.getAttribute("loggedInUser") == null) {
	        return "redirect:/connexion-site"; // Rediriger vers la page de connexion si non connecté
	    }

	    // Récupérer le nom de l'utilisateur connecté
	    String nomUtilisateur = (String) session.getAttribute("loggedInUser");
	    Integer idUtilisateur = (Integer) session.getAttribute("userId"); // Si l'ID utilisateur est stocké en session

	    // Ajouter les informations utilisateur au modèle
	    model.addAttribute("nomUtilisateur", nomUtilisateur);
	    model.addAttribute("idUtilisateur", idUtilisateur);

	    // Récupérer la liste des catégories et les ajouter au modèle
	    List<String> categories = service.getAllCategories(); // Méthode pour récupérer les catégories
	    model.addAttribute("categories", categories);

	    // Créer un nouvel objet Depense pour lier le formulaire
        depense depense = new depense();
        model.addAttribute("depense", depense); 

	    return "newdep"; // Nom de la vue Thymeleaf pour le formulaire
	}
	
	@PostMapping("/enregistrer-depense")
	public String enregistrerDepense(@ModelAttribute depense depense, HttpSession session) {
	    // Récupérer les informations de l'utilisateur connecté
	    String nomUtilisateur = (String) session.getAttribute("loggedInUser");
	    Integer idUtilisateur = (Integer) session.getAttribute("userId");

	    // Ajouter les informations de l'utilisateur à l'objet dépense
	    depense.setNomUser(nomUtilisateur);
	    depense.setIdUser(idUtilisateur);

	    // Enregistrer la dépense
	    service.enregistrerDepense(depense);

	    return "redirect:/mes-depenses"; // Redirige vers une page de confirmation ou de liste
	}
	
	@GetMapping("/modifier-depense/{id}")
	public String afficherFormulaireModification(@PathVariable("id") int id, HttpSession session, Model model) {
	    if (session.getAttribute("loggedInUser") == null) {
	        return "redirect:/connexion-site"; // Redirige vers la page de connexion si non connecté
	    }

	    // Récupérer la dépense par son ID
	    depense depense = service.chercherdep(id);
	    List<String> categories = service.getAllCategories(); // Récupérer les catégories disponibles

	    // Ajouter les détails de la dépense et les catégories au modèle
	    model.addAttribute("depense", depense);
	    model.addAttribute("categories", categories);

	    return "modifier-depense"; // Vue pour le formulaire de modification
	}
	@PostMapping("/modifier-depense")
	public String modifierDepense(@ModelAttribute depense depense, HttpSession session, Model model) {
	    if (session.getAttribute("loggedInUser") == null) {
	        return "redirect:/connexion-site"; // Redirige vers la page de connexion si non connecté
	    }

	    // Mettre à jour la dépense
	    service.modifierDepense(depense);

	    model.addAttribute("message", "Dépense modifiée avec succès.");
	    return "redirect:/mes-depenses"; // Redirige vers la liste des dépenses
	}


	@PostMapping("/ajouter-depense")
    public String ajouterDepense(@RequestParam("description") String description,
                                  @RequestParam("montant") double montant,
                                  @RequestParam("date") String date,
                                  @RequestParam("nom") String nom,
                                  @RequestParam("nom_cat") String nom_cat,
                                  HttpSession session) {

        // Vérifier si l'utilisateur est connecté
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/mes-depenses";
        }

        // Récupérer les informations utilisateur depuis la session
        String nomUtilisateur = (String) session.getAttribute("loggedInUser");
        int idUtilisateur = (int) session.getAttribute("userId"); // Assurez-vous d'ajouter l'id utilisateur dans la session

        // Créer un objet dépense
        depense depense = new depense();
        depense.setDescription(description);
        depense.setNom(nom);
        depense.setNomCat(nom_cat);
        depense.setMontant(montant);
        depense.setDate(date);
        depense.setIdUser(idUtilisateur);
        depense.setNomUser(nomUtilisateur);

        // Ajouter la dépense
        service.ajouterDepense(depense);

        return "redirect:/depense"; // Rediriger vers une page de liste des dépenses ou confirmation
    }

	
	@PostMapping("/access")
	public String loginUser(@RequestParam String nom,
			               @RequestParam String password,
			               HttpSession session,
                           Model model) {
		
		Utilisateur utilisateur = service.trouverUtilisateurParNomEtPassword(nom, password);

		if (utilisateur != null) {
	        // Stocker les informations utilisateur dans la session
	        session.setAttribute("loggedInUser", utilisateur.getNom());
	        session.setAttribute("userId", utilisateur.getId());

	        // Si l'utilisateur est "admin", rediriger vers /index
	        if ("admin".equals(utilisateur.getNom()) && "admin".equals(password)) {
	            return "redirect:/index";
	        }

	        // Rediriger vers la page d'ajout de dépense
	        return "redirect:/ajouter-depense"; // Rediriger vers la page index.html	
    }
    else {
        model.addAttribute("error", "Nom d'utilisateur ou mot de passe incorrect");
        return "connexion_site";
    }
	}
	 @GetMapping("/dashboard")
	    public String afficherDashboard(HttpSession session) {
	        if (session.getAttribute("loggedInUser") == null) {
	            return "redirect:/connexion_site"; // Redirige vers le login si l'utilisateur n'est pas connecté
	        }
	        return "index"; // Vue du tableau de bord
	    }
	 @GetMapping("/logout")
	    public String logout(HttpSession session) {
	        session.invalidate(); // Supprime les données de session
	        return "redirect:/connexion_site";
	    }
	
	@GetMapping("/index")
	public String index(Model model) {
		List<Utilisateur> utilisateurs= service.listeUser();
		model.addAttribute("utilisateurs", utilisateurs);
		return "index";}
	 @GetMapping("/supprimer/{id}") // Méthode pour supprimer un utilisateur
	    public String supprimerUtilisateur(@PathVariable int id) {
	        service.supprimerUtilisateur(id); // Appelle le service pour supprimer l'utilisateur
	        return "redirect:/index"; // Redirige vers la liste des utilisateurs après suppression
	    }
	 @GetMapping("/sup/{id}") // Méthode pour supprimer un utilisateur
	    public String supprimerdep(@PathVariable int id) {
	        service.supprimerDep(id); // Appelle le service pour supprimer l'utilisateur
	        return "redirect:/depense"; // Redirige vers la liste des utilisateurs après suppression
	    }
	 @GetMapping("/suppr/{id}") // Méthode pour supprimer un utilisateur
	    public String supprimercat(@PathVariable int id) {
	        service.supprimerCat(id); // Appelle le service pour supprimer l'utilisateur
	        return "redirect:/cat"; // Redirige vers la liste des utilisateurs après suppression
	    }
	 @GetMapping("/modifier/{id}") // Affiche le formulaire de modification utilisateur
	    public String afficherFormulaireModification(@PathVariable int id, Model model){
	        Utilisateur utilisateur = service.chercherUser(id);
	        model.addAttribute("utilisateur", utilisateur);
	        return "modifier"; // Le template pour modifier l'utilisateur
	    }
	 @GetMapping("/modifdep/{id}") // Affiche le formulaire de modification
	    public String afficherFormdep(@PathVariable int id, Model model){
	        depense Depense = service.chercherdep(id);
	        model.addAttribute("Depense",Depense);
	        return "modifdep"; // Le template pour modifier l'utilisateur
	    }
	 @GetMapping("/modifcat/{id}") // Affiche le formulaire de modification
	    public String afficherFormcat(@PathVariable int id, Model model){
	        Categorie categorie = service.cherchercat(id);
	        model.addAttribute("categorie",categorie);
	        return "modifcat"; // Le template pour modifier l'utilisateur
	    }
	  @PostMapping("/modifiercat") // Méthode pour enregistrer la 
	    public String modifiercategorie(@ModelAttribute Categorie categorie) {
	        service.modifiercat(categorie); // Appelle le service pour modifier l'utilisateur
	        return "redirect:/cat"; // Redirige vers la liste des utilisateurs après modification
	    }

	    @PostMapping("/modifier") // Méthode pour enregistrer la 
	    public String modifierUtilisateur(@ModelAttribute Utilisateur utilisateur) {
	        service.modifierUtilisateur(utilisateur); // Appelle le service pour modifier l'utilisateur
	        return "redirect:/index"; // Redirige vers la liste des utilisateurs après modification
	    }
	    
	    @PostMapping
	    public ResponseEntity<String> modifierUser(@RequestParam("id") int id,
	                                                       @RequestParam("nom") String nom,
	                                                       @RequestParam("email") String email) {
	        // Vous pouvez ici appeler votre service ou DAO pour mettre à jour les données dans la base
	        // Exemple :
	        Utilisateur utilisateur = service.chercherUser(id);
	         utilisateur.setNom(nom);
	         utilisateur.setEmail(email);
	        
	        service.updateUtilisateur(utilisateur);

	        // Simuler la mise à jour
	        System.out.println("Mise à jour de l'utilisateur " + id + " : " + nom + " " + email);

	        // Répondre avec succès
	        return ResponseEntity.ok("Données modifiées avec succès");
	    }
	    
	    @PostMapping("/modifier-utilisateur")
	    public String modifierUtilisateur(@RequestParam("id") int id,
	                                       @RequestParam("nom") String nom,
	                                       @RequestParam("email") String email) {
	        // Appel du service pour modifier l'utilisateur
	        service.modifierUser(id, nom, email);
	        
	        return "redirect:/index";
	    }
	    
	    @PostMapping("/modifier-categorie")
	    public String modifiercategorie(@RequestParam("id") int id,
	                                       @RequestParam("nom") String nom,
	                                       @RequestParam("description") String description) {
	        // Appel du service pour modifier l'utilisateur
	        service.modifierCat(id, nom, description);
	        
	        return "redirect:/cat";
	    }
	    @PostMapping("/modifcat")
	    public ResponseEntity<String> modifierCat(@RequestParam("id") int id,
	                                                       @RequestParam("nom") String nom,
	                                                       @RequestParam("description") String description) {
	        // Vous pouvez ici appeler votre service ou DAO pour mettre à jour les données dans la base
	        // Exemple :
	        Categorie categorie = service.cherchercat(id);
	         categorie.setNom(nom);
	         categorie.setDescription(description);
	        
	        service.updateCat(categorie);

	        // Simuler la mise à jour
	        System.out.println("Mise à jour de l'utilisateur " + id + " : " + nom + " " + description);

	        // Répondre avec succès
	        return ResponseEntity.ok("Données modifiées avec succès");
	    }
	   
	    
	    
	  
	    
	    
	    
	    @PostMapping("/modifier-dep")
	    public String modifierDepense(@RequestParam("id") int id,
	                                       @RequestParam("nom") String nom,
	                                       @RequestParam("date") String date,
	                                       @RequestParam("description") String description,
	                                       @RequestParam("montant") double montant) {
	        // Appel du service pour modifier l'utilisateur
	        service.modifierDep(id, nom, date, description, montant);
	        
	        return "redirect:/depense";
	    }
	
	@GetMapping("/depense")
	public String depense(Model model) {
		List<depense> dep= service.depParUser();
		model.addAttribute("dep", dep);	
	return "depense";}
	
	  @PostMapping("/modifdep")
	    public ResponseEntity<String> modifierDep(@RequestParam("id") int id,
              @RequestParam("nom") String nom,
              @RequestParam("date") String date,
              @RequestParam("description") String description,
              @RequestParam("montant") double montant) {
	        // Vous pouvez ici appeler votre service ou DAO pour mettre à jour les données dans la base
	        // Exemple :
	        depense Depense= service.chercherdep(id);
	         Depense.setNom(nom);
	        
	        service.updatedep(Depense);

	        // Simuler la mise à jour
	        System.out.println("Mise à jour de l'utilisateur " + id + " : " + nom );

	        // Répondre avec succès
	        return ResponseEntity.ok("succès");
	    }
	
	@GetMapping("/userform")
	public String userform() {
	return "userform";}
	@GetMapping("/cat")
	public String cat(Model model) {
		List<Categorie> categories= service.listcat();
		model.addAttribute("categories", categories);
	return "cat";}
	@GetMapping("/catform")
	public String catform() {
	return "catform";}
	@GetMapping("/depform")
	public String depform() {
		
	return "depform";}
	
	@PostMapping("/savedep")
	public String savedep(depense Depense) {
			int resultat= service.ajouterDep(Depense);
			if(resultat==1) {
				return "redirect:/depense";
			}else {
				System.out.println("Nom de l'utilisateur dans la requete:" );
			return "redirect:/depense";
	}}
	@PostMapping("/savecat")
	public String savecat(Categorie categorie) {
			int resultat= service.enregistrerCat(categorie);
			if(resultat==1) {
				return "redirect:/cat";
			}else {
				System.out.println("Nom de l'utilisateur dans la requete:" );
			return "redirect:/cat";
	}}
	
	@PostMapping("/save")
public String save(Utilisateur utilisateur) {
		int resultat= service.enregistreruser(utilisateur);
		if(resultat==1) {
			return "redirect:/index";
		}else {
			System.out.println("Nom de l'utilisateur dans la requete:" +utilisateur.getNom());
		return "userform";
		}
		
	}
}
