package Building;

import java.util.Random;

public class PlayingArea extends Building {

    public PlayingArea(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Aire de jeux");
    }

    public void triggerDirtying() {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            this.setState(Building.Cleanliness.BAD);
        }
    }
}
