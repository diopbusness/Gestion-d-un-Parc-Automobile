
public class Location {
    private Date dateDebut;
    private Date dateFin;
    private Vehicule vehicule;
    private Client client;
    private static final double PRIX_PAR_JOUR = 50.0;

    public Location(Date dateDebut, Date dateFin, Vehicule vehicule, Client client) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.vehicule = vehicule;
        this.client = client;
        vehicule.louer(); // Lors de la création, le véhicule devient loué
    }

    public long duree() {
        return dateDebut.difference(dateFin);
    }

    public void afficher() {
        System.out.println("Location de " + client.infos());
        System.out.println("Véhicule : " + vehicule.modele);
        System.out.println("Du " + dateDebut + " au " + dateFin);
        System.out.println("Durée : " + duree() + " jours");
        System.out.println("Prix total : " + calculPrix(duree()) + " €");
    }

    public static double calculPrix(long jours) {
        return jours * PRIX_PAR_JOUR;
    }
}
