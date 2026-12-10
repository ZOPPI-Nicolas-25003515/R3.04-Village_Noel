package building;

import character.humanoid.PranksterImp;
import error.Error;
import java.util.ArrayList;
import java.util.Random;

import character.Character;
import character.creature.Creature;

public class WorkShop extends Building {

    public WorkShop(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public WorkShop(String name, Cleanliness state) {
        super(name, state);
    }

    public WorkShop(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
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
