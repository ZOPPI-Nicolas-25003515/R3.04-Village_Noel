package character.humanoid;

import Area.Area;
import prank.Prank;

public class PranksterImp extends Imp{

    private final Imp normalForm;

    /**
     * Constructeur de PranksterImp de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public PranksterImp(String name, String gender, int age,Imp normalForm) {
        super(name, gender, age);
        this.normalForm = normalForm;
    }

     /**
     * Constructeur de PranksterImp complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public PranksterImp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator,Imp normalForm) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.normalForm = normalForm;
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la PranksterImp.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nEvolution : Lutin farceur" +
                super.toString();
    }

    /**
     * Fait faire une farce par lutin farceur.
     * @param prank : Prank qui un type et qui represente une liste de prank possible.
     * @param building : un Building dans lequel s'éffectut cette farce.
     */
    public void makePrank(Prank.PrankType prank, Area area) {
        System.out.println(this.getName() + " a fait une farce de " + prank.getClass() + " !\n");
        for (int i = 0; i < area.getPresent().size(); ++i) {
            if (area.getPresent().get(i) instanceof Humanoid humanoid) humanoid.setChristmasIndicator(this.getChristmasIndicator() + prank.getChristmasValue());
            else area.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 5);
        }
    }
}
