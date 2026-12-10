package building;

import character.Character;
import character.creature.Creature;
import character.humanoid.PranksterImp;
import food.Food;

import java.util.Random;

public class MageSchool extends Building {

    public MageSchool(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public MageSchool(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public MageSchool(String name, Cleanliness state) {
        super(name, state);
    }

    @Override
    public void triggerBuildingEvent(Character character) {
        Random random = new Random();
        int rand;
        if (character instanceof PranksterImp pranksterImp)
            pranksterImp.makePrank(this);
        if (!character.isActive() && character.getFatigueIndicator() > 70) {
            rand = random.nextInt(1,5);
            if (rand == 1) {
                character.setActive(true);
                System.out.println("\n" + character.getName() + " s'est réveillé !");
            }
        }
        rand = random.nextInt(1,5);
        if (character instanceof Creature) {
            character.setChristmasIndicator(character.getChristmasIndicator() + rand);
        }
    }
}
