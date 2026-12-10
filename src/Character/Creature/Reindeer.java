package Character.Creature;

public class Reindeer extends Creature {
    
    /**
     * Constructeur de Reindeer de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Reindeer(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(4);
    }

     /**
     * Constructeur de Reindeer complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Reindeer(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(4);
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la Reindeer.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "Espèce : Renne\n" + super.toString();
    }
}
