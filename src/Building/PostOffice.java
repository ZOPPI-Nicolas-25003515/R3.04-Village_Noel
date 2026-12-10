package Building;

import Error.Error;
import java.util.ArrayList;
import Character.Character;
import Character.Creature.Creature;

public class PostOffice extends Building {
    
    public PostOffice(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Bureau de poste");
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
