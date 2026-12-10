package building;

import java.util.ArrayList;
import java.util.Random;

import character.humanoid.Humanoid;
import character.humanoid.PranksterImp;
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
    public void triggerBuildingEvent(Character character) {
        Random random = new Random();
        int rand;
        if (character instanceof PranksterImp pranksterImp)
            pranksterImp.makePrank(this);
        else if (character.getFatigueIndicator() <= 10) {
            character.setActive(false);
            System.out.println("\n" + character.getName() + " est parti dormir !");
        }
        else if (character.getFatigueIndicator() > 70) {
            rand = random.nextInt(1,5);
            if (rand == 1) {
                character.setActive(true);
                System.out.println("\n" + character.getName() + " s'est réveillé !");
            }
        }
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