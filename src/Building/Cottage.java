package building;

public class Cottage extends Building {

    private Gender genre;

    /**
     * Type utilisé pour définire le genre du chalet.
     * Gender
     */
    protected static enum Gender {
        Men,
        Women;
    }


    
    /**
     * Constructeur de Cottage.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public Cottage(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Chalet");
    }



    /**
     * Renvoie de genre des personnages autorisé à rentrer dans le chalet.
     * @return genre de type Gender.
     */
    public Gender getGender() {
        return genre;
    }

}
