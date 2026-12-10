package building;

public class Workshop extends Building{

    public Workshop(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public Workshop(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }
}
