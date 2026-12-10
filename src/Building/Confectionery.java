package building;

public class Confectionery extends Building{

    /**
     * Constructeur de Confionery.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public Confectionery(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Confiserie");
    }
    
}
