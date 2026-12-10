package building;

import java.time.LocalTime;

public class ClockTower extends Building{
    double area = 25.0;
    int capacity = 0;
    
    private LocalTime date;

    public ClockTower() {
        super("Tour de l'Horloge", Cleanliness.CLEAN);
    }

    public LocalTime getDate() {
        return date;
    }

}
