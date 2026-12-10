package building;

import error.Error;
import character.Character;
import food.Food;

import java.util.ArrayList;

public class Reserve extends Building {
    private int max;
    private ArrayList<Food.FoodType> stock;


    public Reserve(String name, double area,Cleanliness state, int max) {
        super(name, area, 0, state);
        this.max = max;
    }

    public Reserve(double area, String name,Cleanliness state, boolean isOpen, int stock,int max) {
        super(area, name, 0, state, isOpen);
        this.max = max;
    }

    public Reserve(String name, Cleanliness state, int stock,int max) {
        super(name, state);
        this.max = max;
    }

    public int getMax() {
        return max;
    }



    public void setMax(int max) {
        this.max = max;
    }



    @Override
    public void addPresent(Character character) throws Error{
        throw new Error("Aucun personnage ne peut rentrer dans la réserve.");
    }
}
