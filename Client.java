
public class Client {
    private String nom;
    private int id;

    public Client(String nom, int id) {
        this.nom = nom;
        this.id = id;
    }

    public String infos() {
        return "Client #" + id + " : " + nom;
    }
}
