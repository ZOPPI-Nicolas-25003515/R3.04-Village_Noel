package character.creature;

import strategy.Strategy;

public class SnowMan extends Creature {
    int timeStayed = 0;


    public SnowMan(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public SnowMan(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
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
        this.triggerHunger();
        this.triggerFatigue();
    }
}
