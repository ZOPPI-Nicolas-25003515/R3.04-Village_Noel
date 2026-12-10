package character.humanoid;

import building.PlayingArea;
import building.ToyShop;
import character.Worker;
import character.Fun;
import building.WorkShop;
import building.Building;
import character.humanoid.Humanoid;
import character.humanoid.PranksterImp;
import prank.Prank;
import character.Worker;
import character.Fun;

import java.util.Random;

public class Imp extends Humanoid implements Worker,Fun {
    private boolean isWorking = false;
    private boolean isChilling = false;
    private Prank.PrankType favoritePrank;

    private PranksterImp pranksterForm;

    public Imp(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public Imp(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    public boolean isWorking() {
        return isWorking;
    }

    public boolean isChilling() {
        return isChilling;
    }

    public PranksterImp getPranksterForm() {
        return pranksterForm;
    }

    public Prank.PrankType getFavoritePrank() {
        return favoritePrank;
    }



    public void setWorking(boolean working) {
        isWorking = working;
        if (working) this.setChilling(false);
    }
    public void setChilling(boolean chilling) {
        isChilling = chilling;
        if (chilling) this.setWorking(false);
    }
    public void setFavoritePrank(Prank.PrankType favoritePrank) { this.favoritePrank = favoritePrank;}

    @Override
    public String toString() {
        return "\nEspèce : Lutin" +
                "\nS'amuse : " + isChilling() +
                "\nTravaille : " + isWorking() +
                super.toString();
    }



    public void setPranksterForm(PranksterImp pranksterForm) {
        this.pranksterForm = pranksterForm;
    }



    public void haveFun(Building building) {
        if (building instanceof ToyShop || building instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
    }

    public void work(Building building) {
        if (building instanceof WorkShop) this.setActive(true);
    }

    public void stopWork() {
        this.setWorking(false);
    }

    public void triggerTransform() {
        Random rand = new Random();
        int random;
        if (this.getPranksterForm() != null ) {
            random = rand.nextInt(1,2);
            if (random == 1) this.setPranksterForm(null);
        }
        else {
            random = rand.nextInt(1,12);
            if (random == 1) this.pranksterForm = new PranksterImp(this.getName(),this.getGender(),this.getAge(),this);
        }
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
            else if (this.isWorking) {
                random = rand.nextInt(1,2);
                if (random == 2) {
                    random = rand.nextInt(5, 15);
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
        if (isWorking()) {
            random = rand.nextInt(1,4);
            this.setFatigueIndicator(this.getFatigueIndicator() + random);
        }
        else if (isChilling()) {
            random = rand.nextInt(3,8);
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
            this.triggerTransform();
            this.triggerChristmas();
            this.triggerAction();
        }
    }

}
