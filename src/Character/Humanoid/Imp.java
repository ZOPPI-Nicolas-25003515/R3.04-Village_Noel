package Character.Humanoid;
import Character.Fun;
import Area.Area;
import Prank.*;

public class Imp extends Humanoid implements Fun {
    public Imp(String name, String gender, int age) {
        super(name, gender, age);
    }

    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "Elf{" + super.toString() + "}";
    }

    public void haveFun() {
        this.setChristmasIndicator(this.getChristmasIndicator() + 10);
    }

    public void makePrank(Prank prank, Area area) {
        System.out.println(this.getName() + " a fait une farce de " + prank.getClass() + " !\n");
        for (int i = 0; i < area.getPresent().size(); ++i) {
            if (area.getPresent().get(i) instanceof Humanoid humanoid) humanoid.setChristmasIndicator(this.getChristmasIndicator() + 5);
            else area.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 5);
        }
    }
}
