package character.humanoid;
import building.Building;
import character.Fun;
import Area.Area;
import Character.Fun;
import Building.ToyShop;
import Building.PlayingArea;

public class Child extends Humanoid implements Fun {
    private boolean isChilling = false;

    public Child(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Child(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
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
        if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
    }

}
