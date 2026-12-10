package character.humanoid;
import building.Building;
import character.Character;
import building.Cottage;

public class Humanoid extends Character {

    public Humanoid(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Humanoid(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "\nGroupe : Humanoïdes" + super.toString();
    }

    public void changeActivity(Building building) {
        if (building instanceof Cottage) this.setActive(!this.getActivity());
    }
}
