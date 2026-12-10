import character.humanoid.Imp;
import food.Food;

public class Main {
    public static void main(String[] args) {
        Imp miguel = new Imp("Miguel","M",19);
        System.out.println(miguel);
        miguel.restore(food.FoodType.BISCUITS);
        System.out.println(miguel);
        miguel.transform();
        System.out.println(miguel.getPranksterForm());
    }
}
