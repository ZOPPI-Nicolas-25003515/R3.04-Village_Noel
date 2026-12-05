package Strategy;
import Building.Building;
import Character.Character;
import Food.Food;

import java.util.ArrayList;

public class CheckCharacterStateStrategy implements Strategy{
    private Building building;

    public CheckCharacterStateStrategy(Building building) {
        this.building = building;
    }

    @Override
    public Void execute() {
        for (Character character : this.building.getPresent()) {
            Strategy st = new CheckHungerStrategy(character);
            building.setStrategy(st);
            building.launchStrategy();

            st =
        }
        return null;
    }
}
