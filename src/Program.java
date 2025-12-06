public class Program {
    public static void main(String[] args) {
        Departement d1 = new Departement(1, "Informatique");
        Departement d2 = new Departement(2, "Comptabilité");

        Salarie s1 = new Salarie(100, "Ali", "Hassan", 12000);
        Salarie s2 = new Salarie(101, "Sofia", "Khalid", 9000);
        Salarie s3 = new Salarie(102, "Youssef", "Salmi", 6500);
        Salarie s4 = new Salarie(103, "Sara", "Moussa", 8000);

        d1.ajouterSalarie(s1);
        d1.ajouterSalarie(s2);
        d2.ajouterSalarie(s3);
        d2.ajouterSalarie(s4);

        d1.afficherDetails();
        d2.afficherDetails();
    }
}
