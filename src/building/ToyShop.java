package building;

public class ToyShop extends Building{
    public ToyShop(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public ToyShop(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }
}
