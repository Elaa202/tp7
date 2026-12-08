package Partie2;

public class Parcours {
    private String intitule;
    private String villeDepart; 
    private int duree ;
    
    //constructeur
    public Parcours(String intitule,String villeDepart,int duree){
        this.duree=duree;
        this.intitule=intitule;
        this.villeDepart=villeDepart;
    }
    
    //getters
    public String getIntitule() {
        return intitule;
    }

    public String getVilleDepart() {
        return villeDepart;
    }

    public int getDuree() {
        return duree;
    }

    //Setter
    public void setDuree(int duree) {
        this.duree = duree;
    }
    
    //toString 
    public String toString(){
        return intitule + " - " + villeDepart + " - " + duree + " minutes";
    }
}
