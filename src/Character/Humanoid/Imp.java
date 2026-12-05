package Character.Humanoid;
import Prank.Prank;
import Area.Area;
import Character.Worker;
import Character.Fun;

public class Imp extends Humanoid implements Worker,Fun {
    private boolean isWorking = false;
    private boolean isChilling = false;

    private final PranksterImp pranksterForm;

    public Imp(String name, String gender, int age) {
        super(name, gender, age);
        this.pranksterForm = new PranksterImp(name,gender,age,this);
    }

    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.pranksterForm = new PranksterImp(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator,this);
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
        return "Espèce : Lutin\n" +
                "\nS'amuse : " + isChilling() +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void haveFun(Area area) {
        if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
    }

    public void work(Area area) {
        if (area instanceof WorkShop) {
            this.setActive(true);
        }
    }

    public void stopWork() {
        this.setWorking(false);
    }
}
