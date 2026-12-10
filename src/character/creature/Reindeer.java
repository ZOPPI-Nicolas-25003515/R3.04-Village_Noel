package character.creature;

public class Reindeer extends Creature {
    public Reindeer(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(4);
    }

    public Reindeer(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(4);
    }



    @Override
    public String toString() {
        return "Espèce : Renne\n" + super.toString();
    }
}
