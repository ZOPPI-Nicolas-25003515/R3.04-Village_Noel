package Character.Humanoid;
import Character.Character;
import Area.Area;
import Building.Cottage;

public class Humanoid extends Character {

    /**
     * Constructeur de Humanoid de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Humanoid(String name, String gender, int age) {
        super(name, gender, age);
    }

    /**
     * Constructeur de Humanoid complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Humanoid(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    /**    (non-Javadoc)
     * Affiche la description de l'humanoïde.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nGroupe : Humanoïdes" + super.toString();
    }

    /**
     * Change l'activité de l'humanoïde.
     * @param building de type Building.
     */
    public void changeActivity(Area area) {
        if (area instanceof Cottage) this.setActive(!this.getActivity());
    }
}
