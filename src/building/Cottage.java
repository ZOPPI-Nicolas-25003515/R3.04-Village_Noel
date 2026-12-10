package building;

public class Cottage extends Building {

    public final Gender gender;

    public enum Gender {
        Men,
        Women;
    }

    public Cottage(String name, double area, int capacity, Cleanliness state, Gender gender) {
        super(name, area, capacity, state);
        this.gender = gender;
    }

    public Cottage(double area, String name, int capacity, Cleanliness state, boolean isOpen, Gender gender) {
        super(area, name, capacity, state, isOpen);
        this.gender = gender;
    }

    public Cottage(String name, Cleanliness state, Gender gender) {
        super(name, state);
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }

}
