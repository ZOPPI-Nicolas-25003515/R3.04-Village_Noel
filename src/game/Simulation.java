package game;

import building.Building;
import christmasVillage.ChristmasVillage;
import santaClaus.SantaClaus;
import building.Graveyard;

import java.util.ArrayList;

public class Simulation implements Runnable{
    private final ChristmasVillage village;
    private int time = 0;

    public Simulation(ChristmasVillage village) {
        this.village = village;
    }

    public int getTime() {
        return time;
    }

    public void checkGame() {
        int c = 0;
        for (int i = 0; i < this.village.getBuildings().size(); ++i) {
            for (int j = 0; j < this.village.getBuildings().get(i).getPresent().size(); ++j) {
                c += this.village.getBuildings().get(i).getPresent().get(j).getChristmasIndicator();
            }
        }
        if (c >= 500) {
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
            for (int i = 0; i < village.getBuildings().size(); ++i) {
                village.getBuildings().get(i).updateBuilding(village);
            }
            this.checkGame();
            ++this.time;
        }
    }
}
