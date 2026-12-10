package Building;

public class MageSchool extends Building {

    public MageSchool(double area, int capacity, Cleanliness state, String name) {
        super(area, capacity, state, name);
    }

    public MageSchool(double area, Cleanliness state, String name) {
        super(area, state, name);
    }
}
