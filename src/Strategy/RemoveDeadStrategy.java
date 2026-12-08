package Strategy;
import Building.Building;
import Character.Character;

public class RemoveDeadStrategy implements Strategy{
    private final Building building;
    private final Graveyard graveyard;

    public RemoveDeadStrategy(Building building, Graveyard graveyard) {
        this.building = building;
        this.graveyard = graveyard;
    }



    @Override
    public Void execute() {
        for (int i = 0; i < building.getPresent().size(); ++i) {
            if(!building.getPresent().get(i).isAlive()) move(building.getPresent().get(i),graveyard);
        }
        return null;
    }
}
