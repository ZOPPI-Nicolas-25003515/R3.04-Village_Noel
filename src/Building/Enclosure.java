package Building;

import java.util.ArrayList;
import Error.Error;
import Character.Character;
import Character.Creature.Creature;

public class Enclosure extends Building {
    
    public Enclosure(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Enclos");
    }


    
    public String getTypeCreature(){
        String str = "";
        for (int i=0; i<this.getNbPresent(); i++){
            str = this.getPresent().get(i).getClass().toString();
        }
        return str;
    }

    @Override 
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