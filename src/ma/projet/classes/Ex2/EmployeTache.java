/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.classes.Ex2;

import java.util.Date;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


/**
 *
 * @author lenovo
 */
@Entity
@Table(name = "employe_tache")
@NamedQueries({
    @NamedQuery(
        name = "EmployeTache.findTachesByEmploye",
        query = "select distinct et.tache from EmployeTache et where et.employe.id = :id"
    ),
    @NamedQuery(
        name = "EmployeTache.findTachesByProjet",
        query = "select distinct et.tache from EmployeTache et where et.tache.projet.id = :pid"
    ),
       @NamedQuery(
  name = "EmployeTache.findTachesBetweenDates",
  query = "select distinct et.tache from EmployeTache et where et.dateFinReelle between :d1 and :d2"
),
       @NamedQuery(
    name = "EmployeTache.findByProjetWithDates",
    query = "SELECT et FROM EmployeTache et WHERE et.tache.projet.id = :pid"
)

})
public class EmployeTache {
     @EmbeddedId
     private EmployeTachePK pK;
     @Temporal(TemporalType.DATE)
     private Date dateDebutReelle ;
     @Temporal(TemporalType.DATE)
     private Date dateFinReelle;
     
    @ManyToOne
    @JoinColumn(name = "employe_id", insertable = false, updatable = false)
    private Employe employe;

    @ManyToOne
     @JoinColumn(name = "tache_id", insertable = false, updatable = false)
    private Tache tache;

    public EmployeTache() {
        pK = new EmployeTachePK();
    }

    public EmployeTache(Date dateDebutReelle, Date dateFinReelle, Employe employe, Tache tache) {
        pK = new EmployeTachePK();
        this.pK.setEmploye(employe.getId());
        this.pK.setTache(tache.getId());
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
        this.employe = employe;
        this.tache = tache;
    }

    public EmployeTachePK getpK() {
        return pK;
    }

    public void setpK(EmployeTachePK pK) {
        this.pK = pK;
    }

    public Date getDateDebutReelle() {
        return dateDebutReelle;
    }

    public void setDateDebutReelle(Date dateDebutReelle) {
        this.dateDebutReelle = dateDebutReelle;
    }

    public Date getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(Date dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }

    public Employe getEmploye() {
        return employe;
    }

    public void setEmploye(Employe employe) {
        this.employe = employe;
    }

    public Tache getTache() {
        return tache;
    }

    public void setTache(Tache tache) {
        this.tache = tache;
    }
    
    
}
