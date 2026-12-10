package building;

import java.util.ArrayList;
import error.Error;
import character.Character;
import character.creature.Creature;

public class Enclosure extends Building {

    public Enclosure(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public Enclosure(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public Enclosure(String name, Cleanliness state) {
        super(name, state);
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