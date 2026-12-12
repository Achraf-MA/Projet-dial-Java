import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.CompteJeune;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CompteBancaire c3 = new CompteJeune("J001", "Zineb");
        System.out.println("Frais c3 : " + c3.calculerFraisMensuels());
    }
}