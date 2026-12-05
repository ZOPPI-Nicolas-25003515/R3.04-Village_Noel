package Character.Creature;
import Character.Creature.Creature;

public class WillOWhisp extends Creature {

    public WillOWhisp(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(0);
    }

    public WillOWhisp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(0);
    }



    @Override
    public String toString() {
        return "\nEspèce : Feu-follet" + super.toString();
    }
}