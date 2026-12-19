import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.CompteJeune;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

public class Main {
    public static void main(String[] args) {
        CompteBancaire c1 = new CompteStandard("STD001", "Aya");
        CompteBancaire c2 = new ComptePremium("PRE001", "Sara", 5000);
        CompteBancaire c3 = new ComptePremium("PRE002", "Salima", 8000);

        System.out.println(CompteBancaire.getNombreComptes());          // 3
        System.out.println(ComptePremium.getNombreComptesPremium());    // 2
    }
}