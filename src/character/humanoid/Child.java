package character.humanoid;
import building.Building;
import character.Fun;
import building.ToyShop;
import building.PlayingArea;

import java.util.Random;

public class Child extends Humanoid implements Fun {
    private boolean isChilling = false;

    public Child(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public Child(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    public boolean isChilling() {
        return isChilling;
    }



    public void setChilling(boolean chilling) {
        isChilling = chilling;
    }



    @Override
    public String toString() {
        return
                "\nEspèce : Enfant visiteur" +
                        "\nS'amuse : " + isChilling() +
                        super.toString();
    }

    public void haveFun(Building building) {
        if (building instanceof ToyShop || building instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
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
            if (this.isChilling) {
                random = rand.nextInt(1,2);
                if (random == 2) {
                    random = rand.nextInt(3, 10);
                    this.setFatigueIndicator(this.getFatigueIndicator() - random);
                }
            }
            else {
                random = rand.nextInt(1,3);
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
        if (isChilling()) {
            random = rand.nextInt(3,8);
            this.setFatigueIndicator(this.getFatigueIndicator() + random);
        }
    }

    public void triggerAction() {
        Random rand = new Random();
        int random;
        if (!isChilling()) {
            random = rand.nextInt(1,8);
            if (random == 1) {
                this.setChilling(true);
            }

        }
        else {
            random = rand.nextInt(1,5);
            if (random == 1) {
                this.setChilling(false);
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

