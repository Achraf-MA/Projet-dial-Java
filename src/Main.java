import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.*;

public class Main {
    public static void main(String[] args) {
        Devise mad = new Devise("MAD", "DH");
        CompteBancaire compte = new ComptePremium("PRE003", "Aya", 10000, mad);

        System.out.println(compte.getDevise());
    }
}