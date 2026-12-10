package Character.Humanoid;
import Character.Worker;
import Area.Area;
import Building.PostOffice;


public class ElfPostMan extends Humanoid implements Worker {
    private boolean isWorking = false;

    /**
     * Constructeur de ElfPostMan de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public ElfPostMan(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(2);
    }

     /**
     * Constructeur de ElfPostMan complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public ElfPostMan(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
    }



    /**
     * Renvoie si l'elf postier est en train de travailler ou non.
     * @return isWOrking de type boolean.
     */
    public boolean isWorking() {
        return isWorking;
    }



    /**
     * Change la valeur de travail de l'elf postier entre oui et non.
     * @param working de type boolean.
     */
    public void setWorking(boolean working) {
        isWorking = working;
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la ElfPostMan.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nEspèce : Elfe postier" +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    /**    (non-Javadoc)
     * Met l'elf postier au travail.
     * @see Character.Worker#work(Area)
     */
    public void work(Area area) {
        if (area instanceof PostOffice) this.setWorking(true);
    }

    /**    (non-Javadoc)
     * Met l'elf au repos.
     * @see Character.Worker#stopWork()
     */
    public void stopWork() {
        this.setWorking(false);
    }
}
