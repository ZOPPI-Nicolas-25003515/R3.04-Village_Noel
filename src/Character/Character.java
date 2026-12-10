package character;
import java.util.ArrayList;

import food.Food;


public abstract class Character {
    private String name;
    private String gender;
    private int age;
    private int hungerIndicator = 100;
    private int fatigueIndicator = 100;
    private int christmasIndicator = 100;
    private boolean isActive = false;
    private boolean isAlive = true;
    private ArrayList<Food> inventory;
    private int inventoryCapacity = 3;

    /**
     * Constructeur de Character de la façon la plus simple possible.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     */
    public Character(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    /**
     * Constructeur de Character complet.
     * @param name : String qui est le nom du personnage.
     * @param gender : Gender représentant le genre du personnage.
     * @param age : integer qui est l'age du personnage.
     * @param fatigueIndicator : integer qui représente la fatigue du personnage.
     * @param hungerIndicator : integer qui représente la faim du personnage.
     * @param christmasIndicator : integer qui représent la jauge de pouvoir de noël du personnage.
     */
    public Character(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.fatigueIndicator = fatigueIndicator;
        this.hungerIndicator = hungerIndicator;
        this.christmasIndicator = christmasIndicator;
    }


    /**
     * Renvoie le nom du personnage.
     * @return name de type String.
     */
    public String getName() {
        return name;
    }

    /**
     * Renvoie le genre du personnage.
     * @return gender de type Gender.
     */
    public String getGender() {
        return gender;
    }

    /**
     * Renvoie l'âge du personnage.
     * @return age de type integer.
     */
    public int getAge() {
        return age;
    }

    /**
     * Renvoie la jauge de faim du personnage.
     * @return hungerIndicator de type integer.
     */
    public int getHungerIndicator() {
        return hungerIndicator;
    }

    /**
     * Renvoie la jauge de fatigue du personnage.
     * @return fatigueIndicator de type integer.
     */
    public int getFatigueIndicator() {
        return fatigueIndicator;
    }

    /**
     * Renvoie la jauge de magie de noël du personnage.
     * @return christmasIndicator de type integer.
     */
    public int getChristmasIndicator() {
        return christmasIndicator;
    }

    /**
     * Renvoie l'information de l'activité du personnage.
     * @return isActive de type boolean.
     */
    public boolean getActivity() {
        return this.isActive;
    }

    /**
     * Renvoie l'information de la vivacité du personnage.
     * @return isAlive de type boolean.
     */
    public boolean isAlive() {
        return isAlive;
    }

    /**
     * Renvoie l'information si le personnage est actif.
     * @return isActive de type boolean.
     */
    public boolean isActive() {
        return isActive;
    }

    /**
     * Renvoie la liste de nourriture que possède le personnage.
     * @return inventory de type ArrayList<Food>.
     */
    public ArrayList<Food> getInventory() {
        return inventory;
    }

    /**
     * Renvoie le capacité de l'inventaire du personnage.
     * @return inventoryCapacity de type integer.
     */
    public int getInventoryCapacity() {
        return inventoryCapacity;
    }



    /**
     * Mets name comme étant le nom du personnage.
     * @param name : un String.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Mets gender comme étant le genre du personnage.
     * @param gender : un String.
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * Mets age comme étant l'âge du personnage.
     * @param age : un int.
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Mets hungerIndicator comme étant la faim du personnage.
     * @param hungerIndicator : un integer.
     */
    public void setHungerIndicator(int hungerIndicator) {
        this.hungerIndicator = hungerIndicator >= 0 ? hungerIndicator : 0;
    }

    /**
     * Mets fatigueIndicator comme étant la fatigue du personnage.
     * @param fatigueIndicator : un integer.
     */
    public void setFatigueIndicator(int fatigueIndicator) {
        this.fatigueIndicator = fatigueIndicator >= 0 ? fatigueIndicator : 0;
    }

    /**
     * Mets christmasIndicator comme étant la magie de noël du personnage.
     * @param christmasIndicator : un int.
     */
    public void setChristmasIndicator(int christmasIndicator) {
        this.christmasIndicator = christmasIndicator >= 0 ? christmasIndicator : 0;
    }

    /**
     * Mets alive comme étant le fait d'être en vie du personnage.
     * @param alive : un boolean.
     */
    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    /**
     * Mets active comme étant le fait d'être en activité du personnage.
     * @param active : un boolean.
     */
    public void setActive(boolean active) {
        isActive = active;
    }

    /**
     * Mets inventoryCapacity comme étant la capacité de l'inventaire du personnage.
     * @param inventoryCapacity : un integer.
     */
    public void setInventoryCapacity(int inventoryCapacity) {
        this.inventoryCapacity = inventoryCapacity;
    }



    /**
     * Joue un son.
     */
    public void makeSound () {
        System.out.println("Bonjour !\n");
    }

    /**
     * Premet au personnage de faire monter leurs jauge de faim du personnage.
     * @param food : un type Food.
     */
    public void restore (Food.FoodType food) {
        if (this.getHungerIndicator() == 100) {
            System.out.println("Le personnage ne peut pas avaler cet ingédient.");
            return;
        }
        int hunger = food.getNutritionalValue() + this.hungerIndicator;
        if (hunger > 110) {
            System.out.println("Le personnage n'a pas assez de place pour cet ingrédient.");
        }
        else this.hungerIndicator = hunger;
    }

    /**
     * Ajoute un aliment à l'inventaire du personnage.
     * @param food : un type Food.
     */
    public void addItem (Food food) {
        if (this.getInventory().size() >= this.getInventoryCapacity()) this.inventory.add(food);
        else System.out.println("\n" + this.getName() + " ne peut pas porter plus d'objets !");
    }

    /**
     * Affiche l'inventaire du personnage.
     * @return un String de la liste de l'inventaire.
     */
    public String showInventory () {
        StringBuilder str = new StringBuilder();
        for (Food food : this.inventory) {
            str.append(food);
        }
        return str.toString();
    }

    /**
     * Change l'activité du personnage.
     */
    public void changeActivity() {
        this.isActive = !isActive;
    }

    /**    (non-Javadoc)
     * Affiche la description du personnage.
     * @see java.lang.Object#toString()
     */
    public String toString() {
        return
                "\nNom : '" + name +
                "\nGenre : '" + gender + '\'' +
                "\nAge : " + age +
                "\nBarre de faim : " + hungerIndicator +
                "\nBarre de fatigue : " + fatigueIndicator +
                "\nJauge de magie de Noël : " + christmasIndicator +
                "\nActif : " + isActive +
                "\nEn vie : " + isAlive +
                "\n";
    }

    
}
