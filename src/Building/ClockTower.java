package Building;

import java.time.LocalTime;

public class ClockTower extends Building {
    
    private LocalTime date;
    private int christmasIndicator = 100;

    /**
     * Constructeur de ClockTower.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public ClockTower(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Tour de l'horloge");
        this.date = LocalTime.now();
    }


    
    /**
     * Renvoie la jauge de magie de noël restante.
     * @return christmasIndicator de type integer.
     */
    public int getChristmasIndicator() {
        return christmasIndicator;
    }

    /**
     * Renvoie l'heure et la date.
     * @return date de type LocalTime.
     */
    public LocalTime getDate() {
        return date;
    }

}
