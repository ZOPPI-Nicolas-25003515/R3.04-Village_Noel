import Character.Character;
import Character.Humanoid.Imp;
import Food.Food;

public class Main {
    public static void main(String[] args) {
        Imp miguel = new Imp("Miguel","M",19);
        System.out.println(miguel);
        miguel.restore(Food.FoodType.BISCUITS);
        System.out.println(miguel);
        miguel.transform();
        System.out.println(miguel.getPranksterForm());
        
    }
}
