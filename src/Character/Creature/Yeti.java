package character.creature;

import Area.Area;
import character.Character;

public class Yeti extends Creature{

    /**
     * Constructeur de Yeti de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Yeti(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(7);
    }

     /**
     * Constructeur de Yeti complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Yeti(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(7);
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la Yeti.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nEspèce : Yéti" + super.toString();
    }

    /**
     * Permet de devorer un humanoïde pour remonter la jauge de faim des creatures.
     * @param humanoid de type enfant d'Humanoid.
     * @param building de type Building!;
     */
    public void devoure(Character character, Area area) {
        if (this.getHungerIndicator() <= 65) {
            character.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + character.getName() + " !\n");
            for (int i = 0; i < area.getPresent().size(); ++i) {
                if (!(area.getPresent().get(i) instanceof Yeti)){
                    area.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 50);
                }
            }
        }
    }

}
