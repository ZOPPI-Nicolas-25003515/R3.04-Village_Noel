package character.humanoid;
import building.Building;
import character.Worker;
import building.Building;
import character.Worker;
import building.PostOffice;

import java.util.Random;


public class ElfPostMan extends Humanoid implements Worker {
    private boolean isWorking = false;

    public ElfPostMan(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public ElfPostMan(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    public boolean isWorking() {
        return isWorking;
    }



    public void setWorking(boolean working) {
        isWorking = working;
    }



    @Override
    public String toString() {
        return "\nEspèce : Elfe postier" +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void work(Building building) {
        if (building instanceof PostOffice) this.setWorking(true);
    }

    public void stopWork() {
        this.setWorking(false);
    }

    @Override
    public void triggerFatigue() {
        Random rand = new Random();
        int random;
        if (this.getFatigueIndicator() == 0) {
            this.setActive(false);
            this.setChristmasIndicator(this.getChristmasIndicator() - 15);
            System.out.println("\n" + this.getName() + " s'est effondré de fatigue !");
        }
        else if (!this.isActive()) {
                random = rand.nextInt(1,2);
                if (random == 2) {
                    random = rand.nextInt(5, 10);
                    this.setFatigueIndicator(this.getFatigueIndicator() + random);
            }
        }
        else {
            if (this.isWorking) {
                random = rand.nextInt(1,2);
                if (random == 2) {
                    random = rand.nextInt(5, 15);
                    this.setFatigueIndicator(this.getFatigueIndicator() - random);
                }
            }
            else {
                random = rand.nextInt(1, 3);
                if (random == 3) {
                    random = rand.nextInt(1, 5);
                    this.setFatigueIndicator(this.getFatigueIndicator() - random);
                }
            }
        }
    }

    public void triggerChristmas() {
        Random rand = new Random();
        int random;
        if (isWorking()) {
            random = rand.nextInt(1,4);
            this.setFatigueIndicator(this.getFatigueIndicator() + random);
        }
    }

    public void triggerAction() {
        Random rand = new Random();
        int random;
        if (!isWorking()) {
            random = rand.nextInt(1,8);
            if (random == 1) {
                this.setWorking(true);
            }

        }
        else {
            random = rand.nextInt(1,5);
            if (random == 1) {
                this.setWorking(false);
            }
        }
    }

    @Override
    public void updateCharacter() {
        if (this.isAlive()) {
            this.triggerHunger();
            this.triggerFatigue();
            this.triggerSound();
            this.triggerChristmas();
            this.triggerAction();
        }
    }
}
