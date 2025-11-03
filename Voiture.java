
public class Voiture extends Vehicule {
    private int nbPortes;

    public Voiture(String marque, String modele, int annee, int nbPortes) {
        super(marque, modele, annee);
        this.nbPortes = nbPortes;
    }

    @Override
    public void afficherInfo() {
        System.out.println("Voiture : " + marque + " " + modele + " (" + annee + ") - " + nbPortes + " portes - " +
                (disponible ? "Disponible" : "Louée"));
    }
}
