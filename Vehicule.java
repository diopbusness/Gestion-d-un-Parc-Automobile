public abstract class Vehicule {
    protected String marque;
    protected String modele;
    protected int annee;
    protected boolean disponible;

    public Vehicule(String marque, String modele, int annee) {
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.disponible = true;
    }

    public boolean estDisponible() {
        return disponible;
    }

    public void louer() {
        disponible = false;
    }

    public void rendre() {
        disponible = true;
    }

    public abstract void afficherInfo();
}
