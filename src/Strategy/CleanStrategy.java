package Strategy;
import Building.Building;
import Character.Character;
import java.util.Random;
import Character.Worker;

public class CleanStrategy implements Strategy<Building,Void>{

    public Void execute(Building building) {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            /*
            if (building instanceof PlayingArea) {
                building.setState(Building.Cleanliness.BAD);
            }
            */
            //else if (!building instanceof Reserve) {
                switch (building.getState()) {
                    case Building.Cleanliness.CLEAN -> building.setState(Building.Cleanliness.GOOD);
                    case Building.Cleanliness.GOOD -> building.setState(Building.Cleanliness.BAD);
              //  }
            }
        }
        return null;
    }
}
