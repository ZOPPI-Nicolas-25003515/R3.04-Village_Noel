package Strategy;
import Character.Character;
import Character.Worker;

public class CheckFatigueStrategy implements Strategy{
    private final Character character;

    public CheckFatigueStrategy(Character character) {
        this.character = character;
    }



    @Override
    public Void execute() {
        if (this.character.getFatigueIndicator() == 0) {
            this.character.setActive(false);
            System.out.println("\n" + character.getName() + " s'est effondré de fatigue !");
        }
        return null;
    }
}
