package building;

public class Confectionery extends Building{

    public Confectionery(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public Confectionery(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public Confectionery(String name, Cleanliness state) {
        super(name, state);
    }
}
