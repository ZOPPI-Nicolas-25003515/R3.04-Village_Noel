package building;

import java.time.LocalTime;

public class ClockTower extends Building{
    
    private LocalTime date;
    private int christmasIndicator = 100;

    public ClockTower(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public ClockTower(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }

    public int getChristmasIndicator() {
        return christmasIndicator;
    }

    public LocalTime getDate() {
        return date;
    }

}
