package Partie3;
public class TestParc {
    public static void main(String[] args) {
        Parc parc=new Parc();
        Camion c1 = new Camion(1, "Volvo", 300, 15);
        Velo v1=new Velo(2, "Btwin",20,"VTT");

        parc.ajouter(c1);
        parc.ajouter(v1);

        System.out.println("Equipements disponibles :");
        parc.afficherDisponibles();

        parc.louer(1);

        System.out.println("Après location :");
        parc.afficherDisponibles();

        parc.retourner(1);

        System.out.println("Après retour :");
        parc.afficherDisponibles();
    }
}