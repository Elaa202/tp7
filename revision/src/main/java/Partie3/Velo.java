package Partie3;
public class Velo extends equipement {
    private String typeVelo;

    public Velo(int id,String marque,double prixLocation,String typeVelo){
        super(id,marque,prixLocation);
        this.typeVelo=typeVelo;
    }

    public String getTypeVelo(){
        return typeVelo;
    }

    public String toString(){
        return super.toString()+" - Type : "+typeVelo;
    }
}