package Building;

import Error.Error;
import Character.Character;

public class Reserve extends Building {
    
    private int  stock;



    public Reserve(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Réserve");
        this.stock = 100;
    }



    public int getStock() {
        return stock;
    }



    public void setStock(int stock) {
        this.stock = stock;
    }



    @Override 
    public void addPresent(Character present) throws Error{
        throw new Error("Aucun personnage ne peut rentrer dans la réserve.");
    }
}
