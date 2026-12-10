package Character.Creature;

public class NorthSpirit extends Creature {

    /**
     * Constructeur de NorthSpirit de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public NorthSpirit(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(0);
    }

     /**
     * Constructeur de NorthSpirit complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public NorthSpirit(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(0);
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la NorthSpirit.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nEspèce : Esprit du Nord" + super.toString();
    }
}
