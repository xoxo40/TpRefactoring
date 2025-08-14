package iut.bad;

import java.util.ArrayList;
import java.util.List;

public class Humain implements Consomation {
    String nom;
    String prenom;
    int age;
    List<Humain> amis = new ArrayList<>();

    public Humain(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    public void details(){
        System.out.println(toString());
    }

    public String toString() {
        return "Nom: " + nom + " Prenom: " + " Age: " + age;
    }


    @Override
    public void manger(){
        System.out.println(prenom + " mange.");
    }

    @Override
    public void boire(){
        System.out.println(prenom + " boit.");
    }

    public void ami(Humain h){
        ami(h, 100); // Valeur par defaut 100
    }

    public void ami(Humain h, int dureeJours){
        // Logic metier
    }


}
