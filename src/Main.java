import banque.frais.CalculFraisOperation;
import banque.frais.impl.FraisRetrait;
import banque.frais.impl.FraisVirement;
import banque.model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<CompteBancaire> comptes = new ArrayList<>();

        comptes.add(new CompteStandard("STD001", "Aya"));
        comptes.add(new ComptePremium("PRE001", "Sara", 5000));
        comptes.add(new CompteStandard("STD002", "Salima"));
        comptes.add(new ComptePremium("PRE002", "Hasnae", 8000));
        comptes.add(new ComptePremium("PRE003", "Zineb", 2000));
        comptes.add(new CompteStandard("STD003", "Omar"));

        for (CompteBancaire c : comptes) {
            c.afficherInfos();
            System.out.println("---");
        }
    }
}