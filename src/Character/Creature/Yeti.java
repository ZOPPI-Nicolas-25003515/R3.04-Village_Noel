package Character.Creature;

import Area.Area;
import Character.Humanoid.Humanoid;
import Character.Character;

public class Yeti extends Creature{

    public Yeti(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(7);
    }

    public Yeti(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(7);
    }



    @Override
    public String toString() {
        return "\nEspèce : Yéti" + super.toString();
    }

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
