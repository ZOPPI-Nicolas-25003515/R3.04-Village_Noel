package Building;

public class SantaHouse extends Building {

    /**
     * Constructeur de SantaHouse.
     * @param area : double représente la surface du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public SantaHouse(double area, Cleanliness state){
        super(area, 0, state, "Maison du père Noël");
    }

}