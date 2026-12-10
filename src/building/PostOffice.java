package building;

public class PostOffice extends Building{
    public PostOffice(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public PostOffice(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }
}
