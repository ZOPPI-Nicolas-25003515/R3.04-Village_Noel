package Character.Humanoid;
import Character.Character;
import Area.Area;
import Building.Cottage;

public class Humanoid extends Character {

    public Humanoid(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Humanoid(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "Groupe : Humanoïdes\n" + super.toString();
    }

    public void changeActivity(Area area) {
        if (area instanceof Cottage) this.setActive(!this.getActivity());
    }
}
