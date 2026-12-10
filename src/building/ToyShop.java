package building;

public class ToyShop extends Building {

    public ToyShop(String name, double area, int capacity, Cleanliness state) {
        super(name, area, capacity, state);
    }

    public ToyShop(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        super(area, name, capacity, state, isOpen);
    }

    public ToyShop(String name, Cleanliness state) {
        super(name, state);
    }
}
