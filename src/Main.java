import gestionloisirs.Abri;
import gestionloisirs.Parc;
import gestionloisirs.Surveillant;

public class Main {
    public static void main(String[] args) {
        Surveillant s1 = new Surveillant("Jacob", "Dury", 13);
        Abri a1 = new Abri(1,23);
        Parc p1 = new Parc(a1, s1,400,4,true);
        System.out.println(p1.getSurveillant().getSalaire());

        System.out.println(p1.getAbri().getHeureOuverture());
        System.out.println(p1.getAbri().getHeureFermeture());
    }
}
