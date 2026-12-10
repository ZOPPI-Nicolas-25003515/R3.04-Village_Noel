package food;
public class Food {


    public enum FoodType {
        BISCUITS(15,"biscuit"),
        HOT_CHOCOLATE(10,"chocolat chaud"),
        MARSHMALLOW(10,"marshmallow"),
        OATMEAL(30,"gruau"),
        BARELY_SUGAR(15,"sucre d'orge"),
        CANDIES(10,"bonbons");

        private final int nutritionalValue;
        private final String name;

        private FoodType(int nutritionalValue,String name) {
            this.nutritionalValue = nutritionalValue;
            this.name = name;
        }



        public int getNutritionalValue() {
            return nutritionalValue;
        }

        public String getName() {
            return name;
        }



        public String toString() {
            return "\n" + this.getName();
        }

    }


}

