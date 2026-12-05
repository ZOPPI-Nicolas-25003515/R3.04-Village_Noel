package Building;

public class Enclosure extends Building {
    
    public Enclosure(int area, int capacity, Cleanliness state){
        super(area, capacity, state, "Enclos");
    }

    public String typeCreature(){
        String str = "";
        for (int i=0; i<this.getNbPresent(); i++){
            str = this.getPresent().get(i).getClass().toString();
        }
        return str;
    }

    public void addPresent(Character present){
        if (present.getClass().toString() == typeCreature()){
            this.addPresent(present);
        }        
    }

    public void run() {
    }
}
