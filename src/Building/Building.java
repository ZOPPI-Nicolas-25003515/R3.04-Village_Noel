package Building;

import java.util.ArrayList;
import Error.Error;
import Character.Character;

public class Building{
    private int capacity = 10;
    private Cleanliness state;
    private int nbPresent = 0;
    private ArrayList<Character> present;
    private String name;
    private double area;

    protected static enum Cleanliness {
        BAD,
        GOOD,
        CLEAN;
    }
    


    public Building(double area, int capacity, Cleanliness state, String name){
        this.name = name;
        this.present = new ArrayList<Character>();
        this.state = state;
        this.nbPresent = 0;
        this.capacity = capacity;
        this.area = area;
    }

    public Building(double area, Cleanliness state, String name){
        this.name = name;
        this.present = new ArrayList<Character>();
        this.state = state;
        this.area = area;
    }



    public int getCapacity() {
        return capacity;
    }

    public int getNbPresent() {
        return nbPresent;
    }

    public Cleanliness getState() {
        return state;
    }

    public String getStringCharacter(){
        if (!(present.isEmpty())){
            StringBuilder str = new StringBuilder();
            for (int i=0; i<present.size()-1; i++){
                str.append(present.get(i).toString() + '\n');
            }
            return str.toString();
        }
        return "Aucun personnage présent dans la zone.";
    }

    public ArrayList<Character> getPresent() {
        return present;
    }

    public String getName() {
        return name;
    }

    public double getArea() {
        return area;
    }



    public void setNbPresent(int nbPresent) {
        this.nbPresent = nbPresent;
    }

    public void setPresent(ArrayList<Character> present) {
        this.present = present;
    }




    public String maintenance(){
        if (state == Cleanliness.CLEAN){
            return "Etat du bâtiment: CLEAN";
        } else{
            if (nbPresent == 0){
                return "Netoyage fini" + '\n' + "Etat du batiment: CLEAN";
            }else{
                return "Nett                                                                                                                                                                                oyage impossible, personne(s) presente(s)";
            }
        }
    }

    public void addPresent(Character present) throws Error{
        this.present.add(present);
    }

    /*
    public void updateBuilding(Graveyard g) {
        Strategy strategy = new RemoveDeadStrategy(this);
        this.setStrategy();
    }
    */
}
