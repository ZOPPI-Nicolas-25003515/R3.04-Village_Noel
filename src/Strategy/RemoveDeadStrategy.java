package Strategy;
import Building.Building;
import Character.Character;
import Building.Graveyard;
import SantaClaus.SantaClaus;

public class RemoveDeadStrategy implements Strategy<Building,Void>{
    private final Graveyard graveyard;
    private final SantaClaus santaClaus;

    public RemoveDeadStrategy(Graveyard graveyard, SantaClaus santaClaus) {
        this.graveyard = graveyard;
        this.santaClaus = santaClaus;
    }


    public Void execute(Building building) {
        for (int i = 0; i < building.getPresent().size(); ++i) {
            if(!building.getPresent().get(i).isAlive()) santaClaus.moveCharacter(building.getPresent().get(i),building,graveyard);
        }
        return null;
    }
}
