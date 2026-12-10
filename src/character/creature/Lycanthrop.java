package character.creature;

public class Lycanthrop extends Creature {

    public Lycanthrop(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public Lycanthrop(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "\nEspèce : Lycanthrope" + super.toString();
    }
}
