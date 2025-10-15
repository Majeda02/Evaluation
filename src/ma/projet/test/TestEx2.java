/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import ma.projet.classes.Ex2.Employe;
import ma.projet.classes.Ex2.EmployeTache;
import ma.projet.classes.Ex2.Projet;
import ma.projet.classes.Ex2.Tache;
import ma.projet.service.Ex2.EmployeService;
import ma.projet.service.Ex2.EmployeTacheService;
import ma.projet.service.Ex2.ProjetService;
import ma.projet.service.Ex2.TacheService;

/**
 *
 * @author lenovo
 */
public class TestEx2 {

    public static void main(String[] args) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            // --- Services ---
            ProjetService ps = new ProjetService();
            TacheService ts = new TacheService();
            EmployeService es = new EmployeService();
            EmployeTacheService ets = new EmployeTacheService();

            // --- Création d’un employé ---
            Employe emp = new Employe();
            emp.setNom("BEN-LAGHFIRI");
            emp.setPrenom("Majeda");
            es.create(emp);

            // --- Création d’un projet ---
            Projet projet = new Projet();
            projet.setNom("Gestion de stock");
            projet.setDateDebut(sdf.parse("14/01/2013"));
            projet.setChefProjet(emp); // ✅ important pour la relation employé–projet
            ps.create(projet);

            // --- Création des tâches ---
            Tache t1 = new Tache("Analyse", 1200.0, projet);
            Tache t2 = new Tache("Conception", 1500.0, projet);
            Tache t3 = new Tache("Développement", 3000.0, projet);
            ts.create(t1);
            ts.create(t2);
            ts.create(t3);

            // --- Liaison Employé–Tâches avec dates réelles ---
            ets.create(new EmployeTache(sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), emp, t1));
            ets.create(new EmployeTache(sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), emp, t2));
            ets.create(new EmployeTache(sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), emp, t3));

            // --- Affichage des résultats ---
            System.out.println("Projet : " + projet.getId()
                    + "    Nom : " + projet.getNom()
                    + "    Date début : " + new SimpleDateFormat("dd MMMM yyyy").format(projet.getDateDebut()));
            System.out.println("Liste des tâches :");
            System.out.printf("%-4s %-15s %-18s %-18s\n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");

            List<EmployeTache> taches = ps.getTachesRealiseesWithDatesByProjet(projet.getId());
            for (EmployeTache et : taches) {
                Tache t = et.getTache();
                String debut = sdf.format(et.getDateDebutReelle());
                String fin = sdf.format(et.getDateFinReelle());
                System.out.printf("%-4d %-15s %-18s %-18s\n", t.getId(), t.getNom(), debut, fin);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
