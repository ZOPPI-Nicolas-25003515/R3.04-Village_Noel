package building;

public class Cottage extends Building {

    private Gender gender;

    public enum Gender {
        Man,
        Woman;
    }

    public Cottage(String name, int capacity, int surface, Cleanliness state, Gender gender) {
        super(name, capacity, surface, state);
        this.gender = gender;
    }

    public Cottage(String name, int capacity, int surface, Cleanliness state, boolean isOpen, Gender gender) {
        super(name, capacity, surface, state, isOpen);
        this.gender = gender;
    }

    public Gender getGender() {
        return gender;
    }
}
