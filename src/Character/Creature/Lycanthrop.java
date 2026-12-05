package Character.Creature;
import Character.Humanoid.Humanoid;
import Area.Area;

public class Lycanthrop extends Creature {

    public Lycanthrop(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Lycanthrop(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "\nEspèce : Lycanthrope" + super.toString();
    }



    public void devoure(Humanoid humanoid, Area area) {
        if (this.getHungerIndicator() <= 65) {
            humanoid.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + humanoid.getName() + " !\n");
            for (int i = 0; i < area.getPresent().size(); ++i) {
                if (area.getPresent().get(i) instanceof Humanoid humanoidtest){
                    humanoidtest.setChristmasIndicator(this.getChristmasIndicator() - 50);
                } 
            }
        }
    }
}
