package Tp3;
import java.util.Arrays;
class Produit
{
	int id,quantite;
	String nom,description;
	double prix;
	static Produit[] produits = new Produit[0];
	
	public Produit(int id, String nom, String description, double prix, int quantite) {
	        this.id = id;
	        this.nom = nom;
	        this.description = description;
	        this.prix = prix;
	        this.quantite = quantite;
	    }
	
	
	public static void ajouterProd(Produit p) {
        produits = Arrays.copyOf(produits, produits.length + 1);
        produits[produits.length - 1] = p;
    }

	public static void modifierProd(int id, String nom, String description, double prix, int quantite) {
	    for (int i = 0; i < produits.length; i++) {
	        if (produits[i].id == id) {
	            produits[i].nom = nom;
	            produits[i].description = description;
	            produits[i].prix = prix;
	            produits[i].quantite = quantite;
	            System.out.println("Produit modifié !");
	        }
	        return ;
	    }
	    System.out.println("Produit introuvable !");
	}

	public static void supprimerProd(int id) {
	    for (int i = 0; i < produits.length; i++) {
	        if (produits[i].id == id) {
	            produits[i] = null;
	            System.out.println("Produit supprimé !");
	            return;
	        }
	    }
	    System.out.println("Produit introuvable !");
	}
	public static Produit getProduitByID(int id) {
	    for (int i = 0; i < produits.length; i++) {
	        if ( produits[i].id == id) {
	            return produits[i];
	        }
	    }
	    return null;
	}

	public static void getAllProduit() {
	    for (int i = 0; i < produits.length; i++) {
	        if (produits[i] != null) { 
	            System.out.println(produits[i].id + " - " +produits[i].nom + " - " +
	                produits[i].description + " - " +produits[i].prix + " - " +
	                produits[i].quantite);
	        }
	    }
	}

}
public class Exercice7 {

	public static void main(String[] args) {
		
			Produit p1 = new Produit(1, "PC", "Portable", 7000, 5);
	        Produit p2 = new Produit(2, "Téléphone", "Android", 3000, 10);
	        Produit.ajouterProd(p1);
	        Produit.ajouterProd(p2);
		        System.out.println("Liste des produits :");
		        Produit.getAllProduit();
		        System.out.println("Modification d\'un produit :");
		        Produit.modifierProd(1, "PC Gamer", "Gaming", 9000, 3);
		        System.out.println("Suppression d\'un produit :");
		        Produit.supprimerProd(2);
		        System.out.println("Liste après modification et suppression :");
		        Produit.getAllProduit();
		        System.out.println("Recherche un element par son id :");
		        Produit p = Produit.getProduitByID(1);
		        if (p != null)
		            System.out.println("Produit trouvé : " + p.nom);
		    }
}

