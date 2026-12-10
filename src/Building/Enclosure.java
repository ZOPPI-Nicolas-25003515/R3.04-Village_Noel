package building;

import java.util.ArrayList;

import character.Character;
import character.creature.Creature;
import error.Error;

public class Enclosure extends Building {
    
    /**
     * Constructeur de Enclosure.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public Enclosure(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Enclos");
    }


    /**
     * Renvoie le type de creature actuellement autorisé dans l'enclos
     * @return String du type d'un enfant de Creature
     */
    public String getTypeCreature(){
        String str = "";
        for (int i=0; i<this.getNbPresent(); i++){
            str = this.getPresent().get(i).getClass().toString();
        }
        return str;
    }

    @Override 
    /**
     * Ajoute un personnage dans le bâtiment si cela est possible.
     * @param present Personnage de type Character.
     * @throws Error renvoie une erreur si il n'y a plus assez de place dans le bâtiment ou si le personnage est un humanoïde.
     */
    public void addPresent(Character present) throws Error{
        ArrayList<Character> temp = new ArrayList<Character>();
        temp.add(present);
        if (this.getNbPresent() > 0){
            if (present.getClass().toString() == getTypeCreature()){
                super.addPresent(present);
            }      
        } else if (temp.getFirst() instanceof Creature){
            super.addPresent(present);
        } else {
            throw new Error("Le personnage n'est pas une créature.");
        }
    }
}