package Building;

public class Cottage extends Building {

    private Gender gender;

    protected static enum Gender {
        Man,
        Woman;
    }

    public Cottage(int area, int capacity, Cleanliness state){
        super(area, capacity, state, "Chalet");
    }

    public Gender getGender() {
        return gender;
    }

    public void run() {
    }

}
