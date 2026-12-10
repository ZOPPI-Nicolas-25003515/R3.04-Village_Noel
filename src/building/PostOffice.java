package building;

import error.Error;
import java.util.ArrayList;
import character.Character;
import character.creature.Creature;

public class PostOffice extends Building {

    public PostOffice(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public PostOffice(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public PostOffice(String name, Cleanliness state) {
        super(name, state);
    }

    @Override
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
