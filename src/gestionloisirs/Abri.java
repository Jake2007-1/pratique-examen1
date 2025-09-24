package gestionloisirs;

public class Abri {
    private String identifiant;
    private int heureOuverture;
    private int heureFermeture;
    private static int compteur = 0;

    public Abri( int heureOuverture, int heureFermeture) {
       compteur++;
       if (heureOuverture <= 22 || heureOuverture >= 0){
           this.heureOuverture = heureOuverture;
        } else
            this.heureOuverture = 0;
       if(heureFermeture <= this.heureOuverture || heureFermeture <= 23){
           this.heureFermeture = heureFermeture;
       } else
           this.heureFermeture = 23;
       setIdentifiant();
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public int getHeureOuverture() {
        return heureOuverture;
    }

    public int getHeureFermeture() {
        return heureFermeture;
    }

    public static int getCompteur() {
        return compteur;
    }

    private void setIdentifiant() {
        this.identifiant = "ABRI" + compteur;
    }
}
