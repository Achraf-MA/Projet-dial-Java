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
    }
}