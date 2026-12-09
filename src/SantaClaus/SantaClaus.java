package SantaClaus;
import Building.Building;
import Character.Character;
import Building.Enclosure;
import Character.Creature.Creature;
import Character.Humanoid.Humanoid;
import Strategy.Strategy;
import Building.*;
import Strategy.MoveStrategy;

public class SantaClaus {
    Strategy strategy;



    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }



    public void launchStrategy(Object o) {
        strategy.execute(o);
    }



    public void checkBuilding (Building building) {
        System.out.println(building);
    }

    public void askClean(Building building) {
        building.maintenance();
    }

    public void moveCharacter(Character character, Building buildingStart, Building buildingDest) {
        this.setStrategy(new MoveStrategy(buildingStart,buildingDest));
        if (!buildingDest.isOpen() || buildingDest.getPresent().size() >= buildingDest.getCapacity()) return;
        if (character instanceof Creature ) {
            if (buildingDest instanceof Enclosure enclosure && !character.getClass().toString().equals(enclosure.getTypeCreature())) return;
            if (buildingDest instanceof Workshop || buildingDest instanceof ToyShop || buildingDest instanceof PostOffice) return;
            }
        if (character instanceof Humanoid && buildingDest instanceof Enclosure) return;
        this.launchStrategy(character);
    }

}
