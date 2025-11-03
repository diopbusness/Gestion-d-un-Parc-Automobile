
import java.util.ArrayList;
import java.util.List;

public class ParcAuto {
    private List<Vehicule> vehicules;

    public ParcAuto() {
        vehicules = new ArrayList<>();
    }

    public void ajouterVehicule(Vehicule v) {
        vehicules.add(v);
    }

    public List<Vehicule> listerDisponibles() {
        List<Vehicule> dispo = new ArrayList<>();
        for (Vehicule v : vehicules) {
            if (v.estDisponible()) dispo.add(v);
        }
        return dispo;
    }

    public Vehicule rechercher(String modele) {
        for (Vehicule v : vehicules) {
            if (v.modele.equalsIgnoreCase(modele)) return v;
        }
        return null;
    }
}
