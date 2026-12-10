package building;

import character.Character;
import character.creature.Creature;
import character.humanoid.Humanoid;
import character.humanoid.PranksterImp;
import santaClaus.SantaClaus;

import java.util.Random;

public class Cottage extends Building {

    public final Character.Gender gender;

    public Cottage(String name, double area, int capacity, Cleanliness state, Character.Gender gender) {
        super(name, area, capacity, state);
        this.gender = gender;
    }

    public Cottage(double area, String name, int capacity, Cleanliness state, boolean isOpen, Character.Gender gender) {
        super(area, name, capacity, state, isOpen);
        this.gender = gender;
    }

    public Cottage(String name, Cleanliness state, Character.Gender gender) {
        super(name, state);
        this.gender = gender;
    }


    @Override
    public void triggerBuildingEvent(Character character) {
        Random random = new Random();
        int rand;
        if (character instanceof PranksterImp pranksterImp)
            pranksterImp.makePrank(this);
        else if (character instanceof Humanoid && character.getFatigueIndicator() <= 10) {
            character.setActive(false);
            System.out.println("\n" + character.getName() + " est parti dormir !");
        }
        else if (character instanceof Humanoid && character.getFatigueIndicator() > 70) {
            rand = random.nextInt(1,5);
            if (rand == 1) {
                character.setActive(true);
                System.out.println("\n" + character.getName() + " s'est réveillé !");
            }
        }
    }

    public Character.Gender getGender() {
        return gender;
    }


}
