package Character.Humanoid;
import Prank.Prank;
import Area.Area;
import Character.Worker;
import Character.Fun;
import Building.WorkShop;

public class Imp extends Humanoid implements Worker,Fun {
    private boolean isWorking = false;
    private boolean isChilling = false;

    private PranksterImp pranksterForm;

    public Imp(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(2);

    }

    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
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



    public void setWorking(boolean working) {
        isWorking = working;
    }
    public void setChilling(boolean chilling) {
        isChilling = chilling;
    }




    @Override
    public String toString() {
        return "\nEspèce : Lutin" +
                "\nS'amuse : " + isChilling() +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void transform() {
        this.pranksterForm = new PranksterImp(this.getName(), this.getGender(), this.getAge(), this.getFatigueIndicator(), this.getHungerIndicator(), this.getChristmasIndicator(),this);
    }


    public void haveFun(Area area) {
        //if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
    }

    public void work(Area area) {
        if (area instanceof WorkShop) this.setActive(true);
    }

    public void stopWork() {
        this.setWorking(false);
    }
}
