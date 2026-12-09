package Strategy;

import Building.Building;
import Character.Character;

public class MoveStrategy implements Strategy<Character,Void>{
    Building buildingStart;
    Building buildingDest;

    public MoveStrategy(Building buildingStart, Building buildingDest) {
        this.buildingStart = buildingStart;
        this.buildingDest = buildingDest;
    }

    public Void execute(Character character) {
        buildingDest.getPresent().add(character);
        buildingStart.getPresent().remove(character);
        System.out.println("\n" + character.getName() + " a été déplacé.");
        return null;
    }
}
