package building;

import java.util.ArrayList;

import character.Character;
import error.Error;

public class Building{
    private int capacity;
    private Cleanliness state;
    private int nbPresent;
    private ArrayList<Character> present;
    private String name;
    private double area;

    /**
     * Type utilisé pour définir l'état ménagé du bâtiment.
     * Cleanliness
     */
    protected static enum Cleanliness {
        BAD,
        GOOD,
        CLEAN;
    }
    

    /**
     * Constructeur de Building.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     * @param name : String qui donne le nom du type de bâtiment, en français.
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
     * Constructeur de Building avec une capacité de base de 10.
     * @param area : double représente la surface du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     * @param name : String qui donne le nom du type de bâtiment, en français.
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
     * Renvoie la capacité maximum du bâtiment.
     * @return capacity de type integer
     */
    public int getCapacity() {
        return capacity;
    }
    
    /**
     * Renvoie le nombre de personnage présent dans le bâtiment.
     * @return nbPresent de type integer.
     */
    public int getNbPresent() {
        return nbPresent;
    }
    
    /**
     * Renvoie l'état de propreté du bâtiment.
     * @return state de type Cleanliness.
     */
    public Cleanliness getState() {
        return state;
    }

    /**
     * Renvoie la liste des personnages présent dans le bâtiment. 
     * @return la liste des personnages présent dans le bâtiment en type String.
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
     * Renvoie la liste des personnages présent dans le bâtiment. 
     * @return la liste des personnages présent dans le bâtiment en type ArrayList<Character>.
     */
    public ArrayList<Character> getPresent() {
        return present;
    }

    /**
     * Renvoie le nom du bâtiment.
     * @return name de type String.
     */
    public String getName() {
        return name;
    }

    /**
     * Renvoie la surface du bâtiment.
     * @return arae de type double.
     */
    public double getArea() {
        return area;
    }


    /**
     * Mets un nombre comme le nombre de personne présente dans le bâtiment.
     * @param nbPresent un entier plus petit ou égal à la capacité du bâtiment.
     */
    public void setNbPresent(int nbPresent) {
        this.nbPresent = nbPresent;
    }

    /**
     * Mets une liste de personnage comme la liste de personnage présent dans le bâtiment.
     * @param present une liste de type Character.
     */
    public void setPresent(ArrayList<Character> present) {
        this.present = present;
    }



    /**
     * Fait le ménage du bâtiment si aucun personnage n'est dedans.
     * @return un String avec l'état du bâtiment et si le nettoyage a eu lieu.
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
     * Ajoute un personnage dans le bâtiment si cela est possible.
     * @param present Personnage de type Character.
     * @throws Error renvoie une erreur si il n'y a plus assez de place dans le bâtiment.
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
