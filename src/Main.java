import banque.model.CompteBancaire;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CompteBancaire c1 = new CompteStandard("STD001", "Aya");
        CompteBancaire c2 = new ComptePremium("PRE001", "Sara", 5000);

        c1.afficherInfos();
        System.out.println("---");
        c2.afficherInfos();

        System.out.println("---");
        System.out.println("Frais c1 : " + c1.calculerFraisMensuels());
        System.out.println("Frais c2 : " + c2.calculerFraisMensuels());
    }
}