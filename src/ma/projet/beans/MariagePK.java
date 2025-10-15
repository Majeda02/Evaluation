/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ma.projet.beans;


import java.io.Serializable;

import javax.persistence.Embeddable;

/**
 *
 * @author lenovo
 */
@Embeddable
public class MariagePK implements Serializable{
    
    private int homme;
    private int femme;
    
    

    public MariagePK() {
    }

    public int getHomme() {
        return homme;
    }

    public void setHomme(int homme) {
        this.homme = homme;
    }

    public int getFemme() {
        return femme;
    }

    public void setFemme(int femme) {
        this.femme = femme;
    }
    
    



    
}
