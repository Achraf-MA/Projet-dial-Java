package banque.frais;

@FunctionalInterface
public interface CalculFraisOperation {

    double calculer(double montant);

    default void afficherInformation() {
        System.out.println("Les frais sont calculés en MAD.");
    }
}
