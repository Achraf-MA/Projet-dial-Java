package banque.model;

public class ComptePremium extends CompteBancaire {

    private static int nombreComptesPremium = 0;

    public ComptePremium(String numero, String titulaire, double soldeInitial) {
        super(numero, titulaire, soldeInitial);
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