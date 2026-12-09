package Strategy;
import Building.Building;
import Character.Character;
import java.util.Random;
import Character.Worker;

public class FatigueStrategy implements Strategy<Character,Void>{

    public Void execute(Character character) {
        Random rand = new Random();
        int random;
        if (character.getFatigueIndicator() == 0) {
            character.setActive(false);
            character.setChristmasIndicator(character.getChristmasIndicator() - 15);
            System.out.println("\n" + character.getName() + " s'est effondré de fatigue !");
        }
        else if (!character.isActive()) {
            random = rand.nextInt(1,2);
            if (random == 2) {
                random = rand.nextInt(5, 10);
                character.setFatigueIndicator(character.getFatigueIndicator() + random);
            }
        }
        else {
            random = rand.nextInt(1,3);
            if (random == 3) {
                random = rand.nextInt(1, 5);
                character.setFatigueIndicator(character.getFatigueIndicator() - random);
            }
        }
        return null;
    }
}
