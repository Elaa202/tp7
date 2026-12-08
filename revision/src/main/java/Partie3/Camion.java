package Partie3;

public class Camion extends equipement{
    private double chargeMax;

    public Camion(int id,String marque,double prixLocation,double chargeMax) {
        super(id, marque, prixLocation);
        this.chargeMax=chargeMax;
    }

    public double getChargeMax(){
        return chargeMax;
    }

    public String toString(){
        return super.toString()+" - Charge : "+chargeMax;
    }
}