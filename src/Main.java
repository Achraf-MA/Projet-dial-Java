import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CalculFraisOperation f1 = new FraisVirement();
        CalculFraisOperation f2 = new FraisRetrait();

        System.out.println("Frais virement : " + f1.calculer(1000));
        System.out.println("Frais retrait : " + f2.calculer(1000));
    }
}