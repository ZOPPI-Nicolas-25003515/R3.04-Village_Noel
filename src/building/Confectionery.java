package building;

public class Confectionery extends Building{

    public Confectionery(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public Confectionery(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }
}
