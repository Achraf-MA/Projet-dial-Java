package banque.model;

public class ComptePremium extends CompteBancaire {

    private static int nombreComptesPremium = 0;

    public ComptePremium(String numero, String titulaire, double soldeInitial) {
        this(numero, titulaire, soldeInitial, new Devise("MAD", "DH"));
    }

    public ComptePremium(String numero, String titulaire, double soldeInitial, Devise devise) {
        super(numero, titulaire, soldeInitial, devise);
        nombreComptesPremium++;
    }

    @Override
    public double calculerFraisMensuels() {
        return 25;
    }

    public static int getNombreComptesPremium() {
        return nombreComptesPremium;
    }
}