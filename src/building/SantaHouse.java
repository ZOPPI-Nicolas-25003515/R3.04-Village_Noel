package building;

public class SantaHouse extends Building {
    double area = 50.0;
    double capacity = 0;
    boolean isOpen = false;

    public SantaHouse() {
        super("Maison du Père Noël", Building.Cleanliness.CLEAN);
    }
}