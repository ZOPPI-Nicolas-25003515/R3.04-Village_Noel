package ChristmasVillage;

import Building.Building;
import Character.Humanoid.Imp;
import Food.Food;
import SantaClaus.SantaClaus;
import java.util.ArrayList;
import Prank.Prank;
import game.Simulation;
import Building.Graveyard;

public class ChristmasVillage {
    private SantaClaus santaClaus;
    private Graveyard graveyard;
    private int capacity;
    private int surface;
    private ArrayList<Building> buildings;


    public ChristmasVillage(SantaClaus santaClaus,Graveyard graveyard, int capacity, int surface, ArrayList<Building> buildings) {
        this.santaClaus = santaClaus;
        this.graveyard = graveyard;
        this.capacity = capacity;
        this.surface = surface;
        this.buildings = buildings;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSurface() {
        return surface;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }



    public void setSurface(int surface) {
        this.surface = surface;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }



    public void Game() {
        Thread thread = new Thread(new Simulation(this,this.santaClaus,this.graveyard));
        Imp miguel = new Imp("Miguel","M",19,Prank.PrankType.ROLLED_TOILET_PAPER);
        thread.start();
    }
}
