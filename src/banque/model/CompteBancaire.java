package banque.model;

public abstract class CompteBancaire {
    protected String numero;
    protected String titulaire;
    protected double solde;
    protected boolean actif;
    protected Double plafondRetrait;
    private static int nombreComptes = 0;
    protected Devise devise;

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

    public CompteBancaire(String numero, String titulaire, double soldeInitial, Devise devise) {
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("Solde initial invalide");
        }
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.actif = true;
        this.plafondRetrait = null;
        this.devise = devise;
        nombreComptes++;
    }

    public double getSolde() {
        return solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public String getNumero() {
        return numero;
    }

    public Devise getDevise() {
        return devise;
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
