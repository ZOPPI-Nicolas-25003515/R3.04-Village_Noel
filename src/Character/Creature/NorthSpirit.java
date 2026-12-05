package Character.Creature;

public class NorthSpirit extends Creature {
    public NorthSpirit(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(0);
    }

    public NorthSpirit(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(0);
    }



    @Override
    public String toString() {
        return "\nEspèce : Esprit du Nord" + super.toString();
    }
}
