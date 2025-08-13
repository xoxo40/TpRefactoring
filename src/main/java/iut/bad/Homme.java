package iut.bad;

public class Homme extends Humain {

    public Homme(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }

    public void details(){
        System.out.println("Nom: " + nom + " Prenom: " + " Age: " + age);
    }
}
