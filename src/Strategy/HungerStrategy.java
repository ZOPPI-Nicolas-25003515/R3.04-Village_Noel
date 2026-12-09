package Strategy;
import Character.Character;

import java.util.Random;

public class HungerStrategy implements Strategy<Character,Void>{

    public Void execute(Character character) {
        Random rand = new Random();
        int random;
        if (character.getHungerIndicator() <= 20 && character.getHungerIndicator() > 1 && character.isActive()) {
            if (!character.getInventory().isEmpty()) character.restore(character.getInventory().getFirst());
        }
        else if (character.getHungerIndicator() == 0) {
            character.setAlive(false);
            System.out.println("\n" + character.getName() + " est mort de faim !");
        }
        else {
            random = rand.nextInt(1,3);
            if (random == 3) {
                random = rand.nextInt(3,8);
                character.setHungerIndicator(character.getHungerIndicator() - random);
            }

        }
        return null;
    }
}
