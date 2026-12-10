package character;
import algorithms.InventorySort;
import food.Food;

import java.util.ArrayList;
import java.util.Random;


public abstract class Character {
    private String name;
    private String gender;
    private int age;
    private int hungerIndicator = 100;
    private int fatigueIndicator = 100;
    private int christmasIndicator = 25;
    private boolean isActive = false;
    private boolean isAlive = true;
    private ArrayList<Food.FoodType> inventory;
    private int inventoryCapacity = 3;

    public Character(String name, String gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    public Character(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.fatigueIndicator = fatigueIndicator;
        this.hungerIndicator = hungerIndicator;
        this.christmasIndicator = christmasIndicator;
    }



    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public int getHungerIndicator() {
        return hungerIndicator;
    }

    public int getFatigueIndicator() {
        return fatigueIndicator;
    }

    public int getChristmasIndicator() {
        return christmasIndicator;
    }

    public boolean getActivity() {
        return this.isActive;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public boolean isActive() {
        return isActive;
    }

    public ArrayList<Food.FoodType> getInventory() {
        return inventory;
    }

    public int getInventoryCapacity() {
        return inventoryCapacity;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setHungerIndicator(int hungerIndicator) {
        this.hungerIndicator = hungerIndicator >= 0 ? hungerIndicator : 0;
    }

    public void setFatigueIndicator(int fatigueIndicator) {
        this.fatigueIndicator = fatigueIndicator >= 0 ? fatigueIndicator : 0;
    }

    public void setChristmasIndicator(int christmasIndicator) {
        this.christmasIndicator = christmasIndicator >= 0 ? christmasIndicator : 0;
    }

    public void setAlive(boolean alive) {
        isAlive = alive;
    }

    public void setActive(boolean active) {
        if (!(this.getFatigueIndicator() <= 5 && !this.isActive())) isActive = active;
    }

    public void setInventoryCapacity(int inventoryCapacity) {
        this.inventoryCapacity = inventoryCapacity;
    }





    public void makeSound () {
        System.out.println("Bonjour !\n");
    }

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

    public void addItem (Food.FoodType food) {
        if (this.getInventory().size() >= this.getInventoryCapacity()) {
            this.inventory.add(food);
            InventorySort.execute(this.inventory);
        }
        else System.out.println("\n" + this.getName() + " ne peut pas porter plus d'objets !");
    }

    public String showInventory () {
        StringBuilder str = new StringBuilder();
        for (Food.FoodType food : this.inventory) {
            str.append(food);
        }
        return str.toString();
    }



    public void triggerFatigue() {
        Random rand = new Random();
        int random;
        if (this.getFatigueIndicator() == 0) {
            this.setActive(false);
            this.setChristmasIndicator(this.getChristmasIndicator() - 15);
            System.out.println("\n" + this.getName() + " s'est effondré de fatigue !");
        }
        else if (!this.isActive()) {
            random = rand.nextInt(1,2);
            if (random == 2) {
                random = rand.nextInt(5, 10);
                this.setFatigueIndicator(this.getFatigueIndicator() + random);
            }
        }
        else {
            random = rand.nextInt(1,3);
            if (random == 3) {
                random = rand.nextInt(1, 5);
                this.setFatigueIndicator(this.getFatigueIndicator() - random);
            }
        }
    }



    public void triggerHunger() {
        Random rand = new Random();
        int random;
        if (this.getHungerIndicator() <= 20 && this.getHungerIndicator() > 1 && this.isActive()) {
            if (!this.getInventory().isEmpty()) this.restore(this.getInventory().getFirst());
        }
        else if (this.getHungerIndicator() == 0) {
            this.setAlive(false);
            System.out.println("\n" + this.getName() + " est mort de faim !");
        }
        else {
            random = rand.nextInt(1,3);
            if (random == 3) {
                random = rand.nextInt(3,8);
                this.setHungerIndicator(this.getHungerIndicator() - random);
            }

        }
    }



    public void updateCharacter() {
        this.triggerHunger();
        this.triggerFatigue();
    }

    @Override
    public String toString() {
        return
                "\nNom : " + name +
                "\nGenre : " + gender +
                "\nAge : " + age +
                "\nBarre de faim : " + hungerIndicator +
                "\nBarre de fatigue : " + fatigueIndicator +
                "\nJauge de magie de Noël : " + christmasIndicator +
                "\nActif : " + isActive +
                "\nEn vie : " + isAlive +
                "\n";
    }

    
}
