package Character.Creature;
import Character.Character;

public abstract class Creature extends Character {

    public Creature(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Creature(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }



    @Override
    public String toString() {
        return "\nGroupe : Créatures" + super.toString();
    }
}
