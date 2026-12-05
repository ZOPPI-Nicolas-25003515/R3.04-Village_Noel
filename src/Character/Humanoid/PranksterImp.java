package Character.Humanoid;

import Area.Area;
import Prank.Prank;

public class PranksterImp extends Imp{

    private final Imp normalForm;

    public PranksterImp(String name, String gender, int age,Imp normalForm) {
        super(name, gender, age);
        this.normalForm = normalForm;
    }

    public PranksterImp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator,Imp normalForm) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.normalForm = normalForm;
    }



    @Override
    public String toString() {
        return "Evolution : Lutin farceur\n" +
                super.toString();
    }

    public void makePrank(Prank.PrankType prank, Area area) {
        System.out.println(this.getName() + " a fait une farce de " + prank.getClass() + " !\n");
        for (int i = 0; i < area.getPresent().size(); ++i) {
            if (area.getPresent().get(i) instanceof Humanoid humanoid) humanoid.setChristmasIndicator(this.getChristmasIndicator() + prank.getChristmasValue());
            else area.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 5);
        }
    }
}
