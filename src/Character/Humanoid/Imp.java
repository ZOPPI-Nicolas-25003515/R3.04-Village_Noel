package character.humanoid;
import Area.Area;
import building.WorkShop;
import character.Fun;
import character.Worker;

public class Imp extends Humanoid implements Worker,Fun {
    private boolean isWorking = false;
    private boolean isChilling = false;

    private PranksterImp pranksterForm;

    /**
     * Constructeur de Imp de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Imp(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(2);

    }

     /**
     * Constructeur de Imp complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Imp(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
    }


    public boolean isWorking() {
        return isWorking;
    }

    public boolean isChilling() {
        return isChilling;
    }

    public PranksterImp getPranksterForm() {
        return pranksterForm;
    }



    public void setWorking(boolean working) {
        isWorking = working;
    }
    public void setChilling(boolean chilling) {
        isChilling = chilling;
    }




    @Override
    /**    (non-Javadoc)
     * Affiche la description de la Imp.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return "\nEspèce : Lutin" +
                "\nS'amuse : " + isChilling() +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void transform() {
        this.pranksterForm = new PranksterImp(this.getName(), this.getGender(), this.getAge(), this.getFatigueIndicator(), this.getHungerIndicator(), this.getChristmasIndicator(),this);
    }


    public void haveFun(Area area) {
        //if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
    }

    public void stopHavingFun() {
        this.setChilling(false);
    }

    public void work(Area area) {
        if (area instanceof WorkShop) this.setActive(true);
    }

    public void stopWork() {
        this.setWorking(false);
    }
}
