package Building;

public class Cottage extends Building {

    private Gender genre;

    protected static enum Gender {
        Men,
        Women;
    }


    
    public Cottage(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Chalet");
    }



    public Gender getGender() {
        return genre;
    }

}
