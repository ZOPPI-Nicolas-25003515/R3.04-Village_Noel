package Building;

public class PlayingArea extends Building {
    
    /**
     * Constructeur de PlayingArea.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public PlayingArea(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Aire de jeux");
    }

}
