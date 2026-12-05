package Character.Humanoid;

public class Fairy extends Humanoid{
    public Fairy(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(2);
    }

    public Fairy(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
    }

    @Override
    public String toString() {
        return "\nEspèce : Fée" + super.toString();
    }
}
