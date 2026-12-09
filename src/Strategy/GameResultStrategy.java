package Strategy;

import Building.Building;
import Character.Creature.Creature;
import Character.Humanoid.Humanoid;
import ChristmasVillage.ChristmasVillage;

import java.util.Random;

public class GameResultStrategy implements Strategy<ChristmasVillage, Void>{
    public Void execute(ChristmasVillage village) {
        int c = 0;
        for (int i = 0; i < village.getBuildings().size(); ++i) {
            for (int j = 0; j < village.getBuildings().get(i).getPresent().size(); ++j) {
                c += village.getBuildings().get(i).getPresent().get(j).getChristmasIndicator();
            }
        }
        if (c >= 250) {
            System.out.println("\nVous avez gagné la partie !");
            System.exit(0);
        }
        else if ( c <= 50 ) {
            System.out.println("\nVous avez perdu la partie !");
        }
        return null;
    }
}
