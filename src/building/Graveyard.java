package building;

public class Graveyard extends Building{
    int capacity = 50;
    int surface = 50;

    public Graveyard(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public Graveyard(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }

    /*
    public Graveyard(int area,Cleanliness state){
        super(area,state, "Cimetière");
    }

    public Graveyard(int area,double surface,Cleanliness state){
        super(area,surface,state, "Cimetière");
    }

    public Graveyard(int area,int capacity,double surface,Cleanliness state){
        super(area,capacity,surface,state, "Cimetière");
    }
 */
}
