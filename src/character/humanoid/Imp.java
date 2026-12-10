package character.humanoid;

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

    public Imp(String name, String gender, int age, Prank.PrankType favoritePrank) {
        super(name, gender, age);
        this.setInventoryCapacity(2);
        this.favoritePrank = favoritePrank;
    }

    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator, Prank.PrankType favoritePrank) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
        this.favoritePrank = favoritePrank;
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
    }
    public void setChilling(boolean chilling) {
        isChilling = chilling;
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
        //if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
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
            if (random == 1) this.pranksterForm = new PranksterImp(this.getName(), this.getGender(), this.getAge(), this.getFatigueIndicator(), this.getHungerIndicator(), this.getChristmasIndicator(),this.getFavoritePrank(),this);
        }
    }
}
