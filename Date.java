import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Date {
    private int jour;
    private int mois;
    private int annee;

    public Date(int jour, int mois, int annee) {
        this.jour = jour;
        this.mois = mois;
        this.annee = annee;
    }

    public String toString() {
        return jour + "/" + mois + "/" + annee;
    }

    public long difference(Date autre) {
        LocalDate d1 = LocalDate.of(annee, mois, jour);
        LocalDate d2 = LocalDate.of(autre.annee, autre.mois, autre.jour);
        return ChronoUnit.DAYS.between(d1, d2);
    }
}
