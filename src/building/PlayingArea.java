package building;

import character.Character;
import character.creature.Creature;
import character.humanoid.PranksterImp;

import java.util.Random;

public class PlayingArea extends Building {

    public PlayingArea(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public PlayingArea(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public PlayingArea(String name, Cleanliness state) {
        super(name, state);
    }

    public void triggerDirtying() {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            this.setState(Building.Cleanliness.BAD);
        }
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
        rand = random.nextInt(1,8);
        character.setChristmasIndicator(character.getChristmasIndicator() + rand);
        }
}
