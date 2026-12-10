package building;

public class Graveyard extends Building{
    int capacity = 50;
    double area = 30.0;

    public Graveyard(String name, Cleanliness state) {
        super("Cimetière", Building.Cleanliness.CLEAN);
    }
}
