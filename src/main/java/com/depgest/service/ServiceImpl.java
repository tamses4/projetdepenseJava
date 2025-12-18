package com.depgest.service;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.depgest.dao.CategorieDAO;
import com.depgest.dao.UtilisateurDAO;
import com.depgest.dao.depenseDAO;
import com.depgest.modele.Categorie;
import com.depgest.modele.Utilisateur;
import com.depgest.modele.depense;

@Service
public class ServiceImpl implements IService {
	@Autowired
	private UtilisateurDAO utilisateurDAO;
	@Autowired
	private depenseDAO DepenseDAO;
	@Autowired
	private CategorieDAO categorieDAO;
	
	public ServiceImpl() {}
	 @Autowired
	    private JdbcTemplate jdbcTemplate;

	    public boolean verifierUtilisateur(String nom, String password) {
	        String sql = "SELECT COUNT(*) FROM utilisateur WHERE nom = ? AND password = ?";
	        int count = jdbcTemplate.queryForObject(sql, Integer.class, nom, password);
	        return count > 0;
	    }
	    public List<String> getAllCategories() {
	        String sql = "SELECT nom FROM categorie"; // Supposons que la table categorie a une colonne nom
	        return jdbcTemplate.query(sql, (rs, rowNum) -> rs.getString("nom"));
	    }
	    
	    public List<depense> trouverDepensesParUtilisateur(Integer idUtilisateur) {
	        String sql = "SELECT * FROM depense WHERE id_user = ? ORDER BY date DESC";
	        return jdbcTemplate.query(sql, ps -> ps.setInt(1, idUtilisateur), (rs, rowNum) -> {
	            depense depense = new depense();
	            depense.setId(rs.getInt("id"));
	            depense.setDate(rs.getString("date"));
	            depense.setDescription(rs.getString("description"));
	           
	            depense.setMontant(rs.getDouble("montant"));
	            depense.setNom(rs.getString("nom"));
	            depense.setNomCat(rs.getString("nom_cat"));
	           
	            return depense;
	        });
	    }

	    
	    public void ajouterDepense(depense depense) {
	        String sql = "INSERT INTO depense (date, description,  id_user, montant,  nom, nom_cat, nom_user) " +
	                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
	        jdbcTemplate.update(sql,  depense.getDate(),
	                depense.getDescription(),
	                depense.getIdUser(),
	                depense.getMontant(),
	                depense.getNom(),
	                depense.getNomCat(),
	                depense.getNomUser());
	    }
	    public Utilisateur trouverUtilisateurParNomEtPassword(String nom, String password) {
	        String sql = "SELECT id, nom FROM utilisateur WHERE nom = ? AND password = ?";
	        try {
	        	 return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
	                 // Mapper les résultats de la requête dans un objet Utilisateur
	                 Utilisateur utilisateur = new Utilisateur();
	                 utilisateur.setId(rs.getInt("id"));
	                 utilisateur.setNom(rs.getString("nom"));
	                 return utilisateur;
	             }, nom, password); // Fournir les paramètres directement
	         } catch (Exception e) {
	             return null;  // Aucun utilisateur trouvé
	        }
	    }
	
	@Override
	public int  enregistreruser(Utilisateur utilisateur) {
		Utilisateur u=utilisateurDAO.save(utilisateur);
		if(u.getId()>0) {
			System.out.println("Succès!!!");
			return 1;
		}else {
			System.out.println("Erreur!!!");
			return 0;
	}}

	@Override
	public int enregistrerCat(Categorie categorie) {
		Categorie c=categorieDAO.save(categorie);
		if(c.getId()>0) {
			System.out.println("Succès!!!");
			return 1;
		}else {
			System.out.println("Erreur!!!");
			return 0;
	}}

	@Override
	public List<Utilisateur> listeUser() {
		// TODO Auto-generated method stub
		  List<Utilisateur> utilisateurss = utilisateurDAO.findAll(); // Exemple de récupération
		    System.out.println("Nombre d'utilisateurs récupérés: " + utilisateurss.size()); // Log
		    return utilisateurss;
	}

	
	

	@Override
	public void supprimerDep(int id) {
		DepenseDAO.deleteById(id);
		
	}

	@Override
	public int modifier(String montant) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Utilisateur chercherUser(int id) {
		// TODO Auto-generated method stub
		 return utilisateurDAO.findById(id).orElse(null); 
		 //return utilisateurDAO.findById(id).get();
	}

	@Override
	public int ajouterDep(depense depense) {
		DepenseDAO.save(depense);
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public List<depense> depParUser() {
		// TODO Auto-generated method stub
		return DepenseDAO.findAll();
	}

	@Override
	public Categorie cherchercat(int id) {
		// TODO Auto-generated method stub
		return categorieDAO.findById(id).get();
	}

	@Override
	public List<Categorie> listcat() {
		// TODO Auto-generated method stub
		return categorieDAO.findAll();
	}

	@Override
	  public Categorie chercherCatParNom(String nom) {
	        return categorieDAO.findByNom(nom);
	    
	}
	@Override
	 public  void supprimerUtilisateur(int id) {
	       utilisateurDAO.deleteById(id); // Supprime l'utilisateur par ID
	    }

	@Override
	public void modifierUtilisateur(Utilisateur utilisateur) {
		// TODO Auto-generated method stub
		
		 utilisateurDAO.save(utilisateur);
		
	}
	@Override
	public void modifiercat(Categorie categorie) {
		// TODO Auto-generated method stub
		
		 categorieDAO.save(categorie);
		
	}
	public Utilisateur modifierUser(int id, String nom, String email) {
	        // Trouver l'utilisateur par son ID
	        Utilisateur utilisateur = utilisateurDAO.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
	        
	        // Modifier les informations
	        utilisateur.setNom(nom);
	        utilisateur.setEmail(email);
	        
	        // Sauvegarder l'utilisateur mis à jour
	        return utilisateurDAO.save(utilisateur);
	    }

	@Override
	public void updateUtilisateur(Utilisateur utilisateur) {
		// TODO Auto-generated method stub
		
	}
	public depense modifierDep(int id, String nom,String date,String description, double montant) {
        // Trouver l'utilisateur par son ID
        depense Depense = DepenseDAO.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        
        // Modifier les informations
        Depense.setNom(nom);
        Depense.setDate(date);
        Depense.setMontant(montant);
        Depense.setDescription(description);
        
        // Sauvegarder l'utilisateur mis à jour
        return DepenseDAO.save(Depense);
    }

@Override
public void updatedep(depense Depense) {
	// TODO Auto-generated method stub
	
}

@Override
public depense chercherdep(int id) {
	// TODO Auto-generated method stub
	return DepenseDAO.findById(id).orElse(null); 
	
}

@Override
public Categorie chercherCat(int id) {
	// TODO Auto-generated method stub
	return null;
}

@Override
public void updateCat(Categorie categorie) {
	// TODO Auto-generated method stub
	
}

@Override
public Categorie modifierCat(int id, String nom, String description) {
	//  // Trouver l'utilisateur par son ID
    Categorie categorie = categorieDAO.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
    
    // Modifier les informations
    categorie.setNom(nom);
    categorie.setDescription(description);
    
    // Sauvegarder l'utilisateur mis à jour
    return categorieDAO.save(categorie);
	
}

@Override
public void supprimerCat(int id) {
	// TODO Auto-generated method stub
	categorieDAO.deleteById(id);
	
}

@Override
public boolean verifierUser(String nom, String email, String password) {
	// TODO Auto-generated method stub
	utilisateurDAO.existsByNomAndPasswordAndEmail(nom,password,email);
	return false;
}

@Override
public boolean verifierAdmin(String nom, String email, String password) {
	// TODO Auto-generated method stub
	return false;
}
@Override
public void enregistrerDepense(depense depense) {
	  String sql = "INSERT INTO depense (date, description, id_user, montant, nom, nom_cat,nom_user) VALUES (?, ?, ?, ?, ?, ?, ?)";
      jdbcTemplate.update(sql,
    		  
    		  
    		  depense.getDate(),
    		  depense.getDescription(),
    		  depense.getIdUser(),
              depense.getMontant(),
              depense.getNom(),
              depense.getNomCat(),
             
              depense.getNomUser());
	// TODO Auto-generated method stub
	
}
@Override
public void modifierDepense(depense depense) {
	String sql = "UPDATE depense SET nom = ?, date = ?, montant = ?, nom_cat = ?, description = ? WHERE id = ?";
    jdbcTemplate.update(sql, depense.getNom(), depense.getDate(), depense.getMontant(), depense.getNomCat(), depense.getDescription(), depense.getId());
}

@Override
public List<depense> getDepensesByUserId(int userId) {
    String sql = "SELECT * FROM depense WHERE id_user = ?";

    // Exécution de la requête pour récupérer une liste de maps
    List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, userId);

    // Conversion de la liste de maps en liste d'objets Depense
    List<depense> depenses = new ArrayList<>();
    for (Map<String, Object> row : rows) {
        depense depense = new depense();
        depense.setId((Integer) row.get("id"));
        depense.setNom((String) row.get("nom"));
        depense.setDescription((String) row.get("description"));
        depense.setMontant((Double) row.get("montant"));
        depense.setDate((String) row.get("date"));
        depense.setIdUser((Integer) row.get("id_user"));
        
        depenses.add(depense);
    }

    return depenses;
}


	
	
	

}
