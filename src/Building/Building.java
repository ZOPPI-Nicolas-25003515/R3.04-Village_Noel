package Building;

import java.util.ArrayList;
import Error.Error;
import Character.Character;

public class Building{
    private int capacity;
    private Cleanliness state;
    private int nbPresent;
    private ArrayList<Character> present;
    private String name;
    private double area;

    protected static enum Cleanliness {
        BAD,
        GOOD,
        CLEAN;
    }
    

    /**
     * Building constructor
     * @param area : double representing the building's surface area.
     * @param capacity : integer representing the building's maximum capacity.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) defining the building's cleanliness.
     * @param name : String giving the building's name, in French.
     */
    public Building(double area, int capacity, Cleanliness state, String name){
        this.name = name;
        this.present = new ArrayList<Character>();
        this.state = state;
        this.nbPresent = 0;
        this.capacity = capacity;
        this.area = area;
    }

    /**
     * Building constructor
     * @param area : double representing the building's surface area.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) defining the building's cleanliness.
     * @param name : String giving the building's name, in French.
     */
    public Building(double area, Cleanliness state, String name){
        this.name = name;
        this.present = new ArrayList<Character>();
        this.state = state;
        this.nbPresent = 0;
        this.capacity = 10;
        this.area = area;
    }


    /**
     * Returns the capacity of the building.
     * @return int : capacity
     */
    public int getCapacity() {
        return capacity;
    }
    
    /**
     * Returns the number of presents in the building.
     * @return int : nbPresent
     */
    public int getNbPresent() {
        return nbPresent;
    }
    
    /**
     * Returns the state of cleanliness of the building.
     * @return Cleanliness : state
     */
    public Cleanliness getState() {
        return state;
    }

    /**
     * Returns the list of all characters in the building.
     * @return String : List of characters in the building.
     */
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

    /**
     * Returns the list of all characters in the building. 
     * @return ArrayList<Character> : present
     */
    public ArrayList<Character> getPresent() {
        return present;
    }

    /**
     * Returns the building's name.
     * @return String : name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the building's area.
     * @return double : area
     */
    public double getArea() {
        return area;
    }


    /**
     * Sets the numbers of character in the building.
     * @param nbPresent : int
     */
    public void setNbPresent(int nbPresent) {
        this.nbPresent = nbPresent;
    }

    /**
     * Sets the list of character in the building.
     * @param present : ArrayList<Character>
     */
    public void setPresent(ArrayList<Character> present) {
        this.present = present;
    }



    /**
     * Performs the maintenance of the building.
     * @return String : Cleanliness state of the building and whether the maintenance was successful.
     */
    public String maintenance(){
        if (state == Cleanliness.CLEAN){
            return "Etat du bâtiment: CLEAN";
        } else{
            if (nbPresent == 0){
                return "Netoyage fini" + '\n' + "Etat du batiment: CLEAN";
            }else{
                return "Netoyage impossible, personne(s) presente(s)" + '\n' + "Etat du batiment: " + state.toString();
            }
        }
    }

    /**
     * Adds a character to the list of characters present in the building if there is enough space left.  
     * @param present : Character
     * @throws Error
     */
    public void addPresent(Character present) throws Error{
        if (this.getNbPresent() < this.getCapacity()){
            this.present.add(present);
            this.setNbPresent(this.getNbPresent()+1);
        } else {
            throw new Error("La capacité du bâtiments est pleine.");
        }
        
    }
}
