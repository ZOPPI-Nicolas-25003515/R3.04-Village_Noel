package building;

public class Enclosure extends Building {

    public Enclosure(String name, int capacity, int surface, Cleanliness state) {
        super(name, capacity, surface, state);
    }

    public Enclosure(String name, int capacity, int surface, Cleanliness state, boolean isOpen) {
        super(name, capacity, surface, state, isOpen);
    }

    public String getTypeCreature(){
        String str = "";
        for (int i=0; i<this.getNbPresent(); i++){
            str = this.getPresent().get(i).getClass().toString();
        }
        return str;
    }

    public void addPresent(Character present){
        if (present.getClass().toString() == getTypeCreature()){
            this.addPresent(present);
        }        
    }
}
