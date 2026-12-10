package santaClaus;
import building.Building;
import character.Character;
import building.Enclosure;
import character.creature.Creature;
import character.humanoid.Humanoid;

import building.*;

public class SantaClaus {

    public void checkBuilding (Building building) {
        System.out.println(building);
    }

    public void askClean(Building building) {
        building.maintenance();
    }

    public void move(Character character, Building buildingStart, Building buildingDest) {
        buildingDest.getPresent().add(character);
        buildingStart.getPresent().remove(character);
        System.out.println("\n" + character.getName() + " a été déplacé.");
    }

    public void moveCharacterInside(Character character, Building buildingStart, Building buildingDest) {
        if (!buildingDest.isOpen() || buildingDest.getPresent().size() >= buildingDest.getCapacity()) return;
        if (character instanceof Creature ) {
            if (buildingDest instanceof Enclosure enclosure && !character.getClass().toString().equals(enclosure.getTypeCreature())) return;
            if (buildingDest instanceof WorkShop || buildingDest instanceof ToyShop || buildingDest instanceof PostOffice) return;
            }
        if (character instanceof Humanoid && buildingDest instanceof Enclosure) return;
        this.move(character,buildingStart,buildingDest);
    }
}
