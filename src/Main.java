import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {

        CalculFraisOperation fraisPromotion = new CalculFraisOperation() {
            @Override
            public double calculer(double montant) {
                return 0;
            }
        };

        System.out.println("Frais promotion : " + fraisPromotion.calculer(1000));
    }
}