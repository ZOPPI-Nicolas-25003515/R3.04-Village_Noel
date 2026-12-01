package Building;

import java.util.ArrayList;

public class Enclosure extends Building {
    
    public Enclosure(int area, int capacity, Cleanliness state){
        super(area, capacity, state, "Enclos");
    }

    public String typeCreature(){
        ArrayList pres = new ArrayList<Character>();
        for (int i=0; i<this.getNbPresent(); i++){
            pres = this.getPresent();
            
        }
        return "";
    }

}
