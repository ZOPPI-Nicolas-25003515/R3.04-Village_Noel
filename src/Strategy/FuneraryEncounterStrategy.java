package Strategy;

import Building.Building;
import Character.Character;
import Character.Creature.Creature;
import Character.Humanoid.Humanoid;

import java.util.Random;

public class FuneraryEncounterStrategy implements Strategy<Creature, Void>{
    Building building;

    public FuneraryEncounterStrategy(Building building) {
        this.building = building;
    }

    public Void execute(Creature creature) {
        Random rand = new Random();
        int random;

        for (int i = 0; i < building.getPresent().size(); ++i) {
            if (building.getPresent().get(i) instanceof Humanoid humanoid) {
                //if (humanoid.isNoisy()) random = rand.nextInt(1, 7);
                //else
                    if (!humanoid.isActive()) random = rand.nextInt(1, 4);
                else random = rand.nextInt(1, 10);
                if (random == 1) creature.devoure(humanoid, building);
            }
        }

        return null;
    }
}
