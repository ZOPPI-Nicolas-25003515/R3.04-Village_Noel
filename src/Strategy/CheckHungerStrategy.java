package Strategy;
import Character.Character;

public class CheckHungerStrategy implements Strategy{
    private final Character character;

    public CheckHungerStrategy(Character character) {
        this.character = character;
    }



    @Override
    public Void execute() {
        if (this.character.getHungerIndicator() <= 20 && this.character.getHungerIndicator() > 1) {
            if (!character.getInventory().isEmpty()) character.restore(character.getInventory().getFirst());
        }
        else if (this.character.getHungerIndicator() == 0) {
            this.character.setAlive(false);
            System.out.println("\n" + character.getName() + " est mort de faim !");
        }
        return null;
    }
}
