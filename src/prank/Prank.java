package Prank;
public class Prank {

    public enum PrankType {
        MAGIC_MILK(8, "lait magique"),
        STOCKINGS_SOUP(6, "soupe aux bas"),
        ROLLED_TOILET_PAPER(5, "papier toilette roulé"),
        DARTING_EYES(8, "yeux remuants"),
        ZIP_LINE(6, "tyrolienne");

        private final int christmasValue;
        private final String name;

        PrankType(int christmasValue, String name){
            this.christmasValue = christmasValue;
            this.name = name;
        }



        public int getChristmasValue(){
            return christmasValue;
        }
        public String getName() {
            return name;
        }



        public String toString() {
            return "\n" + this.getName();
        }
    }

}

