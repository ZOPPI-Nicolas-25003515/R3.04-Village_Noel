package building;

import character.creature.Creature;
import character.humanoid.PranksterImp;
import christmasVillage.ChristmasVillage;
import character.Character;
import food.Food;

import java.util.Random;

public class Confectionery extends Building{

    public Confectionery(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public Confectionery(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public Confectionery(String name, Cleanliness state) {
        super(name, state);
    }

    public void triggerPickCandy(Character character) {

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
        rand = random.nextInt(1,4);
        if (rand == 1) {
            rand = random.nextInt(1,5);
            switch (rand) {
                case 1 : character.addItem(Food.FoodType.BARELY_SUGAR);
                case 2 : character.addItem(Food.FoodType.BISCUITS);
                case 3 : character.addItem(Food.FoodType.CANDIES);
                case 4 : character.addItem(Food.FoodType.MARSHMALLOW);
            }
        }
    }
}
