package Building;

public class ToyShop extends Building {
    
    /**
     * Constructeur de ToyShop.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public ToyShop(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Magasin de jouets");
    }

}
