package Partie3;
import java.util.ArrayList;

public class Parc {
    private ArrayList<equipement> listeEquipements;

    public Parc(){
        listeEquipements=new ArrayList<>();
    }

    public void ajouter(equipement e){
        if (rechercher(e.getId())==null){
            listeEquipements.add(e);
        }
    }

    public void afficherDisponibles(){
        for (equipement e:listeEquipements){
            if (e.isDisponible()) {
                System.out.println(e);
            }
        }
    }

    public equipement rechercher(int id){
        for (equipement e:listeEquipements){
            if (e.getId()==id) {
                return e;
            }
        }
        return null;
    }

    public void modifier(int id,String marque,double prix){
        equipement e=rechercher(id);
        if (e !=null){
            e.setMarque(marque);
            e.setPrixLocation(prix);
        }
    }

    public void supprimer(int id){
        equipement e =rechercher(id);

        if (e !=null&&e.isDisponible()) {
            listeEquipements.remove(e);
        }
    }

    public void louer(int id){
        equipement e =rechercher(id);
        if (e !=null) {
            e.louer();
        }
    }

    public void retourner(int id){
        equipement e=rechercher(id);
        if (e!=null){
            e.retourner();
        }
    }
}