package Character.Creature;

import Strategy.Strategy;
import Strategy.HungerStrategy;
import Strategy.FatigueStrategy;

public class SnowMan extends Creature {
    int timeStayed = 0;



    public SnowMan(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(1);
    }

    public SnowMan(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(1);
    }



    public int getTimeStayed() {
        return timeStayed;
    }



    public void setTimeStayed(int timeStayed) {
        this.timeStayed = timeStayed;
    }



    @Override
    public String toString() {
        return "\nEspèce : Bonhomme de neige" + super.toString();
    }

    public void checkTimeStayed () {
        if (this.getTimeStayed() >= 10) melt();
        else this.setTimeStayed(this.getTimeStayed() + 1);
    }

    public void melt() {
        System.out.println("\n" + this.getName() + " a fondu !");
        this.setAlive(false);
    }

    @Override
    public void updateCharacter() {
        this.checkTimeStayed();
        Strategy st = new HungerStrategy();
        this.setStrategy(st);
        this.launchStrategy(this);
        st = new FatigueStrategy();
        this.setStrategy(st);
        this.launchStrategy(this);
    }
}
