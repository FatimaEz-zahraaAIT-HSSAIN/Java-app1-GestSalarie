public class Salarie implements Comparable<Salarie> {
    private int matricule;
    private String nom;
    private String prenom;
    private double salaire;
    private Departement departement; // ManyToOne

    public Salarie(int matricule, String nom, String prenom, double salaire) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.salaire = salaire;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setDepartement(Departement departement) {
        this.departement = departement;
    }

    @Override
    public String toString() {
        return matricule + " - " + nom + " " + prenom + " | Salaire: " + salaire;
    }

    // Pour trier par salaire
    @Override
    public int compareTo(Salarie s) {
        return Double.compare(this.salaire, s.salaire);
    }
}
