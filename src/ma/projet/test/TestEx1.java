/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.test;

import java.util.Date;
import ma.projet.classes.Ex1.Categorie;
import ma.projet.classes.Ex1.Commande;
import ma.projet.classes.Ex1.LigneCommandeProduit;
import ma.projet.classes.Ex1.Produit;
import ma.projet.service.Ex1.CategorieService;
import ma.projet.service.Ex1.CommandeService;
import ma.projet.service.Ex1.LigneCommandeService;
import ma.projet.service.Ex1.ProduitService;

/**
 *
 * @author lenovo
 */
public class TestEx1 {
    public static void main(String[] args) {
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cmdService = new CommandeService();
        LigneCommandeService lcs = new LigneCommandeService();
        // --- Création de catégories et produits ---
        Categorie c1 = new Categorie(1,"CAT01", "Ordinateurs");
        cs.create(c1);

        Produit p1 = new Produit(1,"ES12", 120);
        p1.setCategorie(c1);
        ps.create(p1);

        Produit p2 = new Produit(2,"ZR85", 100);
        p2.setCategorie(c1);
        ps.create(p2);

        Produit p3 = new Produit(3,"EE85", 200);
        p3.setCategorie(c1);
        ps.create(p3);

        // --- Affichage produits par catégorie ---
        System.out.println("Produits de la catégorie Ordinateurs :");
        for (Produit p : ps.getProduitsByCategorie(c1.getId())) {
            System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
        }

        // --- Produits dont le prix > 100 DH ---
        System.out.println("\nProduits dont le prix > 100 DH :");
        for (Produit p : ps.getProduitsPrixSup100()) {
            System.out.println(p.getReference() + " - " + p.getPrix());
        }
        
        

        // --- Création d’une commande ---
        Commande commande = new Commande();
        cmdService.create(commande);

        
        lcs.create(new LigneCommandeProduit(7,commande, p1));
        lcs.create(new LigneCommandeProduit(14, commande, p2));
        lcs.create(new LigneCommandeProduit(5, commande, p3));
        

        // --- Produits d’une commande ---
        System.out.println("\nCommande: " + commande.getId());
        System.out.println("Référence\tPrix\tQuantité");
        for (Object[] obj : cmdService.getProduitsByCommande(commande.getId())) {
            System.out.println(obj[0] + "\t" + obj[1] + "\t" + obj[2]);
        }
    }
}
