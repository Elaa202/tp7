package Partie2;

public class TestParcours {
    public static void main(String[] args) {
        Parcours p1=new Parcours("Visite historique","Monastir",60);
        Parcours p2=new Parcours("Promenade","Mahdia",45);
        
        ParcoursGuide p3=new ParcoursGuide("Découverte touristique","Djerba",90,"Alaa");
         
         //Affichage
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        //Modif duree
        p1.setDuree(30);
        System.out.println(p1); 
    }
}