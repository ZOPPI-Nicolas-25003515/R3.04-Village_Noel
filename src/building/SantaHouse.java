package building;

public class SantaHouse extends Building {

    public SantaHouse(String name, int capacity, int surface, Cleanliness state) {
        super("Maison du Père Noël", capacity, surface, state);
    }

    public SantaHouse(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super("Maison du Père Noël", capacity, surface, state, isOpen);
    }
}