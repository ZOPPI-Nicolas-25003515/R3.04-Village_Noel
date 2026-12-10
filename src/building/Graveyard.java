package building;

import character.creature.Creature;
import christmasVillage.ChristmasVillage;

public class Graveyard extends Building{
    int capacity = 50;
    double area = 30.0;

    public Graveyard() {
        super("Cimetière", Building.Cleanliness.CLEAN);
    }

    @Override
    public void updateBuilding(ChristmasVillage village) {
    }
}
