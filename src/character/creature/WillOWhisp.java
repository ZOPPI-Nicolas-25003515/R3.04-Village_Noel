package character.creature;

public class WillOWhisp extends Creature {

    public WillOWhisp(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public WillOWhisp(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "\nEspèce : Feu-follet" + super.toString();
    }
}