package game;

import ChristmasVillage.ChristmasVillage;
import SantaClaus.SantaClaus;
import Building.Graveyard;
import Strategy.Strategy;
import Strategy.GameResultStrategy;

public class Simulation implements Runnable{
    private final ChristmasVillage village;
    private final SantaClaus santaClaus;
    private final Graveyard graveyard;
    private Strategy strategy;
    private int time = 0;

    public Simulation(ChristmasVillage village, SantaClaus santaClaus, Graveyard graveyard) {
        this.village = village;
        this.santaClaus = santaClaus;
        this.graveyard = graveyard;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void launchStrategy(Object o) {
        strategy.execute(o);
    }

    public int getTime() {
        return time;
    }

    public void run() {
        setStrategy(new GameResultStrategy());
        for (int i = 0; i < village.getBuildings().size(); ++i) {
            village.getBuildings().get(i).updateBuilding(graveyard,santaClaus);
        }
        this.launchStrategy(this);

        ++this.time;
    }
}
