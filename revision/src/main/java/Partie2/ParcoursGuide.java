package Partie2;

public class ParcoursGuide extends Parcours{
    private String nomGuide ;
    
    //constructeur
    public ParcoursGuide(String intitule,String villeDepart,int duree,String nomGuide){
        super(intitule,villeDepart,duree);
        this.nomGuide=nomGuide;
    }
    
    //setter
    public void setnomGuide(String nomGuide){
        this.nomGuide=nomGuide;
    }
    
    //toString()
    public String toString() {
        return super.toString() + " - Guide : " + nomGuide;
    }
}
