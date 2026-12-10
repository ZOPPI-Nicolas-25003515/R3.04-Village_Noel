package Building;

import java.util.ArrayList;
import Character.Character;
import Character.Creature.Creature;

public class PostOffice extends Building {
    
    public PostOffice(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Bureau de poste");
    }


    
    @Override 
    public void addPresent(Character present){
        ArrayList<Character> temp = new ArrayList<Character>();
        temp.add(present);
        if (!(temp.getFirst() instanceof Creature)){
            super.addPresent(present);
        } else {
            System.out.print("Le personnage est une créature, il n'est pas autorisé à rentrer ici.");
        }
    }

}
