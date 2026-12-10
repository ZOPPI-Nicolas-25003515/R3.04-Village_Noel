package building;

import java.util.Random;

public class PlayingArea extends Building{

    public PlayingArea(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public PlayingArea(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }

    public void triggerDirtying() {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            this.setState(Building.Cleanliness.BAD);
        }
    }
}
