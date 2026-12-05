package Character.Creature;

public class SnowMan extends Creature {
    public SnowMan(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(1);
    }

    public SnowMan(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(1);
    }

    @Override
    public String toString() {
        return "\nEspèce : Bonhomme de neige" + super.toString();
    }
}
