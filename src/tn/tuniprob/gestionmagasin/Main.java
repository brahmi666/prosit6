package tn.tuniprob.gestionmagasin;

public class Main {
    public static void main(String[] args) {
        Magasin magasingenerale = new Magasin(1, "Magasin Générale", "Centre-Ville");
        Magasin monoprix = new Magasin(2, "Monoprix", "Menzah 6");

        magasingenerale.ajouterEmploye(new Caissier(1, "Feres", "Ezzouhour", 700, 666));
        magasingenerale.ajouterEmploye(new Caissier(2, "Rmi Ssi", "Gafsa Centre", 10, 69));
        magasingenerale.ajouterEmploye(new Vendeur(3, "Chams", "Mannouba", 160, 120));
        magasingenerale.ajouterEmploye(new Responsable(4, "Benali", "Ben Arous", 170, 500));
        magasingenerale.ajouterEmploye(new Responsable(5, "Sami", "Ariana", 190, 600));

        monoprix.ajouterEmploye(new Caissier(6, "Hatem", "Menzah", 185, 201));
        monoprix.ajouterEmploye(new Vendeur(7, "Mouna", "Menzah", 150, 110));
        monoprix.ajouterEmploye(new Vendeur(8, "Firas", "Menzah", 140, 130));
        monoprix.ajouterEmploye(new Vendeur(9, "Sonia", "Menzah", 160, 100));
        monoprix.ajouterEmploye(new Responsable(10, "Rami", "Menzah", 180, 600));

        try {
            magasingenerale.ajouterProduit(new Produit(1, "Lait", "Delice", -2.5f));
            magasingenerale.ajouterProduit(new Produit(2, "Pain", "Baguette", 1.0f));
            magasingenerale.ajouterProduit(new Produit(3, "Painaa", "Baguette", 1.0f));
            magasingenerale.ajouterProduit(new Produit(4, "Paina4a", "Bag6uette", 1.0f));


            monoprix.ajouterProduit(new Produit(3, "Jus", "Vitalait", 3.0f));
            monoprix.ajouterProduit(new Produit(4, "Eau", "Safia", 0.8f));
        } catch (MagasinPleinException e) {
            System.out.println(e.getMessage());
        }
     catch (PrixNegatifException e) {
        System.out.println( e.getMessage());
    }
        magasingenerale.afficher();
        monoprix.afficher();






    }
}














/*
package tn.tuniprob.gestionmagasin;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Produit p1 = new Produit(101, "Lait", "Delice", 1.2f, LocalDate.now());
        Produit p2 = new Produit(101, "Lait", "Delice", 1.2f, LocalDate.now());
        Produit p3 = new Produit(102, "Pain", "Baguette", 0.5f, LocalDate.now());
        Magasin m1 = new Magasin(1, "Tunis");
        m1.ajouter(p1);
        m1.ajouter(p3);

        Magasin m2 = new Magasin(2, "Sfax");
        m2.ajouter(p2);
        m2.ajouter(p3);
        System.out.println("--------------------------------------");
        m1.afficher();
        m2.afficher();

        System.out.println("comparer p1 et p2" + p1.comparer(p2));
        System.out.println("Comparer(p1,p2): " + Produit.comparer(p1, p2));
        System.out.println("Comparer(p1,p3): " + Produit.comparer(p1, p3));


        System.out.println("produits total dans tous les magasins: " + Magasin.getTotalmagasins());
        m1.ajouter(p1);

        Magasin maxMagasin = Magasin.comparer(m1, m2);
        if (maxMagasin != null) {
            System.out.println("magasin avec plus de produits est:" + maxMagasin);
        } else {
            System.out.println("les deux magasins ont le meeme produits n");
        }

    }

}
*/