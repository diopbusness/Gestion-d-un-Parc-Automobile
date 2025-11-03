public class Main {
    public static void main(String[] args) {
        // Création du parc
        ParcAuto parc = new ParcAuto();

        // Ajout de véhicules
        Voiture v1 = new Voiture("Toyota", "Corolla", 2020, 4);
        Camion c1 = new Camion("Volvo", "FH16", 2019, 20.5);
        parc.ajouterVehicule(v1);
        parc.ajouterVehicule(c1);

        // Création des clients
        Client cl1 = new Client("Assane Diop", 1);

        // Dates
        Date debut = new Date(1, 11, 2025);
        Date fin = new Date(5, 11, 2025);

        // Location
        Location loc1 = new Location(debut, fin, v1, cl1);
        loc1.afficher();

        // Afficher les véhicules disponibles après location
        System.out.println("\nVéhicules disponibles :");
        for (Vehicule v : parc.listerDisponibles()) {
            v.afficherInfo();
        }

        // Recherche d’un véhicule
        Vehicule recherche = parc.rechercher("FH16");
        if (recherche != null) {
            System.out.println("\nVéhicule trouvé :");
            recherche.afficherInfo();
        }
    }
}
