package iut.bad;

public class Homme extends Humain {

    public Homme(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }

    public void details(){
        System.out.println(toString());
    }

    public String toString() {
        return "Nom: " + nom + " Prenom: " + " Age: " + age;
    }
}
