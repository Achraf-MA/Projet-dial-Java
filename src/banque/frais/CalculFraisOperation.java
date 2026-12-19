package banque.frais;

@FunctionalInterface
public interface CalculFraisOperation {

    double calculer(double montant);

    default void afficherInformation() {
        System.out.println("Les frais sont calculés en MAD.");
    }

    static void afficherRegleGenerale() {
        System.out.println("Une opération bancaire doit avoir un montant positif.");
    }

    static boolean montantValide(double montant) {
        return montant > 0;
    }
}
