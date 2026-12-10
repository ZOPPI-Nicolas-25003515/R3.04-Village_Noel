package Character.Creature;
import Area.Area;
import Building.Building;
import Character.Character;
import Character.Humanoid.Humanoid;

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

    public void devoure(Humanoid humanoid, Building building) {
        if (this.getHungerIndicator() <= 65) {
            humanoid.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + humanoid.getName() + " !\n");
            for (int i = 0; i < building.getPresent().size(); ++i) {
                if (building.getPresent().get(i) instanceof Humanoid humanoidtest){
                    humanoidtest.setChristmasIndicator(this.getChristmasIndicator() - 50);
                }
            }
        }
    }
}
