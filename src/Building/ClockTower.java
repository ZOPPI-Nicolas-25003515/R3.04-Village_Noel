package Building;

import java.time.LocalTime;

public class ClockTower extends Building{
    
    private LocalTime date;
    private int christmasIndicator = 100;

    public ClockTower(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Tour de l'horloge");
        this.date = LocalTime.now();
    }


    
    public int getChristmasIndicator() {
        return christmasIndicator;
    }

    public LocalTime getDate() {
        return date;
    }

    public void run() {

    }

}
