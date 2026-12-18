package banque.frais;

@FunctionalInterface
public interface CalculFraisOperation {
    double calculer(double montant);
}
