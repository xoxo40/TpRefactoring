package iut.bad;

public class Humain {
    String nom;
    String prenom;
    int age;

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


    public void manger(){
        System.out.println(prenom + " mange.");
    }

    public void boire(){
        System.out.println(prenom + " boit.");
    }
}
