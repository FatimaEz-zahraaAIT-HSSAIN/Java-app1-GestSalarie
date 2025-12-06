import java.util.ArrayList;
import java.util.Collections;

public class Departement {
    private int id;
    private String nom;
    private ArrayList<Salarie> salaries;

    public Departement(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.salaries = new ArrayList<>();
    }

    public void ajouterSalarie(Salarie s) {
        salaries.add(s);
        s.setDepartement(this);
    }

    public double totalSalaires() {
        double total = 0;
        for (Salarie s : salaries) {
            total += s.getSalaire();
        }
        return total;
    }

    public void afficherDetails() {
        Collections.sort(salaries); // tri par salaire croissant
        System.out.println("Département : " + nom);
        System.out.println("Liste des salariés :");
        for (Salarie s : salaries) {
            System.out.println("\t- " + s);
        }
        System.out.println("Total des salaires : " + totalSalaires());
        System.out.println("-----------------------------------------");
    }
}
