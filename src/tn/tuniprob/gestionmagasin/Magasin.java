package tn.tuniprob.gestionmagasin;

public class Magasin {
    private int identifiant;
    private String nom;
    private String adresse;

    private static final int CAPACITE_PRODUITS = 2;
    private static final int MAX_EMPLOYES = 20;

    private Produit[] produits = new Produit[CAPACITE_PRODUITS];
    private Employe[] employes = new Employe[MAX_EMPLOYES];

    private int nbProduits;
    private int nbEmployes;

    private static int totalProduits = 0;

    public Magasin(int identifiant, String nom, String adresse) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.nbProduits = 0;
        this.nbEmployes = 0;
    }

    public void ajouterProduit(Produit p) throws MagasinPleinException, PrixNegatifException {
        if (p.getPrix() < 0) {
            throw new PrixNegatifException("Erreur : le prix du produit ne peut pas être négatif");
        }

        if (nbProduits >= CAPACITE_PRODUITS) {
            throw new MagasinPleinException("Magasin plein, impossible d'ajouter un nouveau produit.");
        }

        if (rechercherProduit(p)) {
            System.out.println("Produit déjà existant.");
        } else {
            produits[nbProduits] = p;
            nbProduits++;
            totalProduits++;
        }
    }
    public boolean rechercherProduit(Produit p) {
        for (int i = 0; i < nbProduits; i++) {
            if (produits[i].comparer(p)) {
                return true;
            }
        }
        return false;
    }
    public void ajouterEmploye(Employe emp) {
        if (nbEmployes >= MAX_EMPLOYES) {
            System.out.println("Nombre maximum d'employés atteint.");
        } else if (emp != null) {
            employes[nbEmployes] = emp;
            nbEmployes++;
        }
    }

    public void afficher() {
        System.out.println("ID: " + identifiant + " | Nom: " + nom + " | Adresse: " + adresse + " | Nombre de produits: " + nbProduits);
        for (int i = 0; i < nbProduits; i++) {
            System.out.println(produits[i]);
        }
    }

    @Override
    public String toString() {
        return "ID: " + identifiant + " | Nom: " + nom + " | Adresse: " + adresse + " | Nombre de produits: " + nbProduits;
    }

    public int getNbProduits() {
        return nbProduits;
    }

    public static int getTotalProduits() {
        return totalProduits;
    }

    public Employe[] getEmployes() {
        return employes;
    }

    public static Magasin comparer(Magasin m1, Magasin m2) {
        if (m1.nbProduits > m2.nbProduits) {
            return m1;
        } else if (m2.nbProduits > m1.nbProduits) {
            return m2;
        } else {
            return null; // égaux
        }
    }
}
