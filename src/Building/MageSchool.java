package building;

public class MageSchool extends Building {
    
    /**
     * Constructeur de MageSchool.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public MageSchool(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Ecole de magie");
    }

}
