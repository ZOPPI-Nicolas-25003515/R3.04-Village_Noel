package Character.Humanoid;
import Prank.Prank;
import Area.Area;
import Character.Worker;
import Character.Fun;

public class Imp extends Humanoid implements Worker,Fun {
    private boolean isWorking = false;
    private boolean isChilling = false;

    public Imp(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }


    public boolean isWorking() {
        return isWorking;
    }
    public boolean isChilling() {
        return isChilling;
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

    public void makePrank(Prank.PrankType prank, Area area) {
        System.out.println(this.getName() + " a fait une farce de " + prank.getClass() + " !\n");
        for (int i = 0; i < area.getPresent().size(); ++i) {
            if (area.getPresent().get(i) instanceof Humanoid humanoid) humanoid.setChristmasIndicator(this.getChristmasIndicator() + prank.getChristmasValue());
            else area.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 5);
        }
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
