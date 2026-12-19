import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.CompteJeune;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CalculFraisOperation.afficherRegleGenerale();
        boolean valide = CalculFraisOperation.montantValide(1000);
        System.out.println(valide);

        // CalculFraisOperation remains a functional interface because it still has exactly one abstract method, calculer(double montant).
        // The default method afficherInformation() and the two static methods have an implementation, so they are not abstract and don't count.
        // Lambdas such as montant -> montant * 0.01 still compile, and @FunctionalInterface raises no error.
    }
}