package Building;

public class Graveyard extends Building{
    int capactity = 50;
    double surface = 50.0;

    public Graveyard(int area,int capacity,Cleanliness state){
        super(area,capacity,state, "Cimetière");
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
