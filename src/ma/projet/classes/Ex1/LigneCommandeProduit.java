/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.classes.Ex1;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

/**
 *
 * @author lenovo
 */
@Entity
public class LigneCommandeProduit {
    @EmbeddedId
    private LigneCommandePK pK;
    
    private int quantite;
    
    @ManyToOne
    @JoinColumn(name = "commande_id", insertable = false, updatable = false)
    private Commande commande;
    @ManyToOne
    @JoinColumn(name = "produit_id", insertable = false, updatable = false)
    private Produit produit;

    public LigneCommandeProduit() {
        pK = new LigneCommandePK();
    }

    public LigneCommandeProduit(int quantite, Commande commande, Produit produit) {
        pK = new LigneCommandePK();
        this.pK.setCommande(commande.getId());
        this.pK.setProduit(produit.getId());
        this.quantite = quantite;
        this.commande = commande;
        this.produit = produit;
    }

   

    public LigneCommandePK getpK() {
        return pK;
    }

    public void setpK(LigneCommandePK pK) {
        this.pK = pK;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }
    

}

