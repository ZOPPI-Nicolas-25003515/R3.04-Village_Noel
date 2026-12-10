package Character.Humanoid;

import Area.Area;
import Building.Building;
import Prank.Prank;

public class PranksterImp extends Imp{

    private final Imp normalForm;

    public PranksterImp(String name, String gender, int age,Prank.PrankType favoritePrank,Imp normalForm) {
        super(name, gender, age,favoritePrank);
        this.normalForm = normalForm;
    }

    public PranksterImp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator,Prank.PrankType favoritePrank,Imp normalForm) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator,favoritePrank);
        this.normalForm = normalForm;
    }



    public Imp getNormalForm() {
        return normalForm;
    }



    @Override
    public String toString() {
        return "\nEvolution : Lutin farceur" +
                super.toString();
    }

    public void makePrank(Building building) {
        System.out.println(this.getName() + " a fait une farce de " + this.getFavoritePrank().getClass() + " !\n");
        for (int i = 0; i < building.getPresent().size(); ++i) {
            if (building.getPresent().get(i) instanceof Humanoid humanoid) humanoid.setChristmasIndicator(this.getChristmasIndicator() + this.getFavoritePrank().getChristmasValue());
            else building.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 5);
        }
    }
}
