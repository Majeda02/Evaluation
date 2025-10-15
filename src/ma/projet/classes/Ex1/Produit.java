/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.classes.Ex1;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;


/**
 *
 * @author lenovo
 */
@Entity
@Table(name = "produits")
@NamedQueries({
    @NamedQuery(
        name = "Produit.findPrixSup100",
        query = "FROM Produit p WHERE p.prix > 100"
    )
})
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String reference;
    private float prix;
    
    @ManyToOne
    private Categorie categorie;
    
    @OneToMany(mappedBy = "produit" , fetch = FetchType.EAGER)
    private List<LigneCommandeProduit> ligneCommandeproduits;
    
    public Produit() {
    }

    public Produit(int id, String reference, float prix) {
        this.id = id;
        this.reference = reference;
        this.prix = prix;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public float getPrix() {
        return prix;
    }

    public void setPrix(float prix) {
        this.prix = prix;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    public List<LigneCommandeProduit> getLigneCommandeproduits() {
        return ligneCommandeproduits;
    }

    public void setLigneCommandeproduits(List<LigneCommandeProduit> ligneCommandeproduits) {
        this.ligneCommandeproduits = ligneCommandeproduits;
    }

    
    @Override
    public String toString() {
        return "Produit{" + "id=" + id + ", reference=" + reference + ", prix=" + prix + '}';
    }
    
}
