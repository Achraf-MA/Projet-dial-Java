package banque.model;

public abstract class CompteBancaire {
    protected String numero;
    protected String titulaire;
    protected double solde;
    protected boolean actif;
    protected Double plafondRetrait;
    private static int nombreComptes = 0;

    public CompteBancaire(String numero, String titulaire) {
        this(numero, titulaire, 0);
    }

    public CompteBancaire(String numero, String titulaire, double soldeInitial) {
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("Solde initial invalide");
        }
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.actif = true;
        this.plafondRetrait = null;
        nombreComptes++;
    }

    public void afficherInfos() {
        System.out.println("Numéro : " + numero);
        System.out.println("Titulaire : " + titulaire);
        System.out.println("Solde : " + solde);
        System.out.println("Actif : " + actif);
        System.out.println("Plafond de retrait : " + plafondRetrait);
    }

    public static int getNombreComptes() {
        return nombreComptes;
    }

    public abstract double calculerFraisMensuels();
}
