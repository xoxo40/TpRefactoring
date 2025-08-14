package iut.bad;

public class Femme extends Humain{
    public Femme(String nom, String prenom, int age) {
        super(nom, prenom, age);
    }

    public void main(String args){
        Homme h = new Homme("Rakoto", "Jean", 21);
        Femme f = new Femme("Soa", "Marie", 19);

        f.ami(h);
    }
}
