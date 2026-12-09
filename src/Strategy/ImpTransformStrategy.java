package Strategy;

import Building.Building;
import Character.Humanoid.Imp;
import Character.Humanoid.PranksterImp;
import java.util.Random;

public class ImpTransformStrategy implements Strategy<Imp, Void> {
    Random rand = new Random();
    int random;
    public Void execute(Imp imp) {
        if (imp.getPranksterForm() != null ) {
            random = rand.nextInt(1,2);
            if (random == 1) imp.setPranksterForm(null);
        }
        else {
            random = rand.nextInt(1,12);
            if (random == 1) imp.transform();
        }
        return null;
    }

}
