package character.creature;

import character.Character;
import building.Building;
import character.Character;

public class Yeti extends Creature{

    public Yeti(String name, Gender gender, int age) {
        super(name, gender, age);
    }

    public Yeti(String name, Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }

    @Override
    public String toString() {
        return "\nEspèce : Yéti" + super.toString();
    }

    public void devoure(Character character, Building building) {
        if (this.getHungerIndicator() <= 65) {
            character.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + character.getName() + " !\n");
            for (int i = 0; i < building.getPresent().size(); ++i) {
                if (!(building.getPresent().get(i) instanceof Yeti)){
                    building.getPresent().get(i).setChristmasIndicator(this.getChristmasIndicator() - 50);
                }
            }
        }
    }

}
