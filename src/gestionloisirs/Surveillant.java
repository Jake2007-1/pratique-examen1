package gestionloisirs;

public class Surveillant {
    private String nom;
    private String prenom;
    private int anciennete;
    private double salaire;

    private static final double TAUX_DE_BASE = 17.0;
    private static final double AUGMENTATION = 1.25;

    public Surveillant(String nom, String prenom, int anciennete) {
        this.nom = nom;
        this.prenom = prenom;
        this.anciennete = anciennete < 0 ? 0 : anciennete;
        this.salaire = setSalaire();
    }

    private double setSalaire() {
        double s = TAUX_DE_BASE;
        int plafond = anciennete <= 12 ? anciennete : 12;

        return s = TAUX_DE_BASE + plafond * AUGMENTATION;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAnciennete() {
        return anciennete;
    }

    public double getSalaire() {
        return salaire;
    }
}
