package Strategy;
import Character.Character;

public class FatigueStrategy implements Strategy{
    private final Character character;

    public FatigueStrategy(Character character) {
        this.character = character;
    }



    @Override
    public Void execute() {
        if (this.character.getFatigueIndicator() == 0) {
            this.character.setActive(false);
            System.out.println("\n" + character.getName() + " s'est effondré de fatigue !");
        }
        else if (!this.character.isActive()) this.character.setFatigueIndicator(this.character.getFatigueIndicator() + 5);
        return null;
    }
}
