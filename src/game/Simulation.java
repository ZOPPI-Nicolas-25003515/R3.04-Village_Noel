package game;

import building.Building;
import santaClaus.SantaClaus;
import building.Graveyard;

import java.util.ArrayList;

public class Simulation implements Runnable{
    private final ArrayList<Building> buildings;
    private final SantaClaus santaClaus;
    private final Graveyard graveyard;
    private int time = 0;

    public Simulation( ArrayList<Building> buildings,SantaClaus santaClaus, Graveyard graveyard) {
        this.santaClaus = santaClaus;
        this.graveyard = graveyard;
        this.buildings = buildings;
    }

    public int getTime() {
        return time;
    }

    public void checkGame() {
        int c = 0;
        for (int i = 0; i < this.buildings.size(); ++i) {
            for (int j = 0; j < this.buildings.get(i).getPresent().size(); ++j) {
                c += this.buildings.get(i).getPresent().get(j).getChristmasIndicator();
            }
        }
        if (c >= 250) {
            System.out.println("\nVous avez gagné la partie !");
            System.exit(0);
        }
        else if ( c <= 50 ) {
            System.out.println("\nVous avez perdu la partie !");
            System.exit(0);
        }
    }

    public void run() {
        System.out.println("Bienvenue dans le Village de Noël !");
        while (true) {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            for (int i = 0; i < buildings.size(); ++i) {
                buildings.get(i).updateBuilding(graveyard,santaClaus);
            }
            this.checkGame();
            ++this.time;
        }
    }
}
