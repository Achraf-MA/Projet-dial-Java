import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.CompteJeune;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CalculFraisOperation fraisWeekend = montant -> montant * 0.005;
        CalculFraisOperation fraisVirement = montant -> montant * 0.01;
        CalculFraisOperation fraisRetrait = montant -> montant * 0.02;
        System.out.println(fraisVirement.calculer(1000));
        System.out.println(fraisRetrait.calculer(1000));
        System.out.println(fraisWeekend.calculer(1000));
        fraisWeekend.afficherInformation();
    }
}