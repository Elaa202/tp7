package Partie3;
public class equipement {

    private int id;
    private String marque;
    private double prixLocation;
    private boolean disponible;

    public equipement(int id, String marque, double prixLocation) {
        this.id = id;
        this.marque = marque;
        this.prixLocation = prixLocation;
        this.disponible = true;
    }

    public int getId() {
        return id;
    }

    public String getMarque() {
        return marque;
    }

    public double getPrixLocation() {
        return prixLocation;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setPrixLocation(double prixLocation) {
        if (prixLocation >= 0) {
            this.prixLocation = prixLocation;
        }
    }

    public void louer() {
        if (disponible) {
            disponible = false;
            System.out.println("Location effectuée");
        } else {
            System.out.println("Equipement non disponible");
        }
    }

    public void retourner() {
        disponible = true;
    }

    @Override
    public String toString() {
        return id + " - " + marque + " - "
                + prixLocation + " DT - " + disponible;
    }
}