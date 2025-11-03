public class Camion extends Vehicule {
    private double capacite; // en tonnes

    public Camion(String marque, String modele, int annee, double capacite) {
        super(marque, modele, annee);
        this.capacite = capacite;
    }

    @Override
    public void afficherInfo() {
        System.out.println("Camion : " + marque + " " + modele + " (" + annee + ") - " + capacite + " tonnes - " +
                (disponible ? "Disponible" : "Loué"));
    }
}
