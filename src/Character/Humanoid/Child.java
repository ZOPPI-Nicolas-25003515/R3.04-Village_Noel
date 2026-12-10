package Character.Humanoid;
import Area.Area;
import Character.Fun;
import Building.ToyShop;
import Building.PlayingArea;

public class Child extends Humanoid implements Fun {
    private boolean isChilling = false;

    /**
     * Constructeur de Child de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Child(String name, String gender, int age) {
        super(name, gender, age);
    }

     /**
     * Constructeur de Child complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Child(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }



    /**
     * Renvoie si l'enfant est en train de s'amuser et de se détendre.
     * @return isChilling de type boolean.
     */
    public boolean isChilling() {
        return isChilling;
    }



    /**
     * Change l'état de l'enfant entre en train de s'amuser ou ne s'amuse pas.
     * @param chilling de type boolean
     */
    public void setChilling(boolean chilling) {
        isChilling = chilling;
    }



    @Override
    /**    (non-Javadoc)
     * Affiche la description de la Child.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return
                "\nEspèce : Enfant visiteur" +
                        "\nS'amuse : " + isChilling() +
                        super.toString();
    }

    /**    (non-Javadoc)
     * Affiche si l'enfant est en trainde s'amuser.
     * @see Character.Fun#haveFun(Area)
     */
    public void haveFun(Area area) {
        if (area instanceof ToyShop || area instanceof PlayingArea) this.setChilling(true);
    }

    /**    (non-Javadoc)
     * Fait en sorte que l'enfant arrete de s'amuser.
     * @see Character.Fun#stopHavingFun()
     */
    public void stopHavingFun() {
        this.setChilling(false);
    }

}
