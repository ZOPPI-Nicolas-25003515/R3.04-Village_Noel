package building;

import java.util.Random;

public class PlayingArea extends Building {

    public PlayingArea(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public PlayingArea(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public PlayingArea(String name, Cleanliness state) {
        super(name, state);
    }

    public void triggerDirtying() {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            this.setState(Building.Cleanliness.BAD);
        }
    }
}
