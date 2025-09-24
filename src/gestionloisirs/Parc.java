package gestionloisirs;


public class Parc {

   private Abri abri;
   private Surveillant surveillant;
   private double superficie;
   private int heureEclairage;
   private boolean fontaine;

   public Parc(Abri abri, Surveillant surveillant, double superficie, int heureEclairage, boolean fontaine) {
      this.abri = abri;
      this.surveillant = surveillant;
      this.superficie = superficie;
      this.heureEclairage = heureEclairage % 23;
      this.fontaine = fontaine;
   }

   public Abri getAbri() {
      return abri;
   }

   public Surveillant getSurveillant() {
      return surveillant;
   }

   public double getSuperficie() {
      return superficie;
   }

   public int getHeureEclairage() {
      return heureEclairage;
   }

   public boolean isFontaine() {
      return fontaine;
   }
}
