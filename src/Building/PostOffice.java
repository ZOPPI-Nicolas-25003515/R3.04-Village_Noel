package building;

import character.Character;
import character.creature.Creature;
import error.Error;

import java.util.ArrayList;

public class PostOffice extends Building {
    
    /**
     * Constructeur de PostOffice.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public PostOffice(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Bureau de poste");
    }


    
    @Override 
    /**
     * Ajoute un personnage dans le bâtiment si cela est possible.
     * @param present Personnage de type Character.
     * @throws Error renvoie une erreur si il n'y a plus assez de place dans le bâtiment ou si le personnage est une creature.
     */
    public void addPresent(Character present) throws Error{
        ArrayList<Character> temp = new ArrayList<Character>();
        temp.add(present);
        if (!(temp.getFirst() instanceof Creature)){
            super.addPresent(present);
        } else {
            throw new Error("Le personnage est une créature, il n'est pas autorisé à rentrer ici.");
        }
    }

}
