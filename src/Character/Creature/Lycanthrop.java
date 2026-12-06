package Character.Creature;

import Character.Pack.Pack;
import Character.Humanoid.Humanoid;
import Area.Area;

public class Lycanthrop extends Creature {

    public enum AgeCategory {
        YOUNG,
        ADULT,
        OLD
    }

    public enum DominanceRank {
        ALPHA("α"),
        BETA("β"),
        GAMMA("γ"),
        DELTA("δ"),
        EPSILON("ε"),
        OMEGA("ω");

        private final String symbol;

        DominanceRank(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    private AgeCategory ageCategory;
    private int strength;
    private int dominationFactor;
    private DominanceRank rank;
    private double level;
    private double impulsivenessFactor;
    private Pack pack;

    public Lycanthrop(String name, String gender, int age) {
        super(name, gender, age);
        this.ageCategory = AgeCategory.ADULT;
        this.strength = 10;
        this.dominationFactor = 0;
        this.rank = DominanceRank.OMEGA;
        this.impulsivenessFactor = 0.5;
        this.pack = null;
        computeLevel();
    }

    public Lycanthrop(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.ageCategory = AgeCategory.ADULT;
        this.strength = 10;
        this.dominationFactor = 0;
        this.rank = DominanceRank.OMEGA;
        this.impulsivenessFactor = 0.5;
        this.pack = null;
        computeLevel();
    }

    public double computeLevel() {
        int ageBonus = switch (ageCategory) {
            case YOUNG -> 1;
            case ADULT -> 3;
            case OLD -> 2;
        };
        int rankBonus = (rank != null) ? (DominanceRank.values().length - rank.ordinal()) : 0;
        this.level = strength + dominationFactor + ageBonus + rankBonus;
        return this.level;
    }

    public void displayCharacteristics() {
        String packName = (pack != null) ? pack.getName() : "Solitaire";
        String rankSymbol = (rank != null) ? rank.getSymbol() : "Aucun";
        System.out.println("\nNom : " + getName()
                + "\nGenre : " + getGender()
                + "\nAge : " + getAge()
                + "\nCatégorie d'age : " + ageCategory
                + "\nForce : " + strength
                + "\nFacteur de domination : " + dominationFactor
                + "\nRang : " + rankSymbol
                + "\nNiveau : " + level
                + "\nFacteur d'impétuosité : " + impulsivenessFactor
                + "\nMeute : " + packName);
    }

    public void howl(String howlType) {
        System.out.println(getName() + " pousse un hurlement : " + howlType);
    }

    public void hearHowl(Lycanthrop sender, String howlType) {
        if (isAlive()) {
            System.out.println(getName() + " entend le hurlement de " + sender.getName() + " : " + howlType);
        }
    }

    public void leavePack() {
        if (pack != null) {
            Pack previousPack = this.pack;
            this.pack = null;
            this.rank = null;
            previousPack.removeLycanthrop(this);
            System.out.println(getName() + " quitte sa meute et devient solitaire.");
        }
    }

    public void transformIntoHuman() {
        System.out.println(getName() + " se transforme en humain.");
        if (pack != null && level < 15) {
            leavePack();
        }
    }

    @Override
    public String toString() {
        return "\nEspèce : Lycanthrope" + super.toString();
    }

    public void devoure(Humanoid humanoid, Area area) {
        if (this.getHungerIndicator() <= 65) {
            humanoid.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + humanoid.getName() + " !\n");
            for (int i = 0; i < area.getPresent().size(); ++i) {
                if (area.getPresent().get(i) instanceof Humanoid humanoidtest) {
                    humanoidtest.setChristmasIndicator(this.getChristmasIndicator() - 50);
                }
            }
        }
    }

    public AgeCategory getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(AgeCategory ageCategory) {
        this.ageCategory = ageCategory;
        computeLevel();
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
        computeLevel();
    }

    public int getDominationFactor() {
        return dominationFactor;
    }

    public void setDominationFactor(int dominationFactor) {
        this.dominationFactor = dominationFactor;
        computeLevel();
    }

    public DominanceRank getRank() {
        return rank;
    }

    public void setRank(DominanceRank rank) {
        this.rank = rank;
        computeLevel();
    }

    public double getLevel() {
        return level;
    }

    public double getImpulsivenessFactor() {
        return impulsivenessFactor;
    }

    public void setImpulsivenessFactor(double impulsivenessFactor) {
        this.impulsivenessFactor = impulsivenessFactor;
    }

    public Pack getPack() {
        return pack;
    }

    public void setPack(Pack pack) {
        this.pack = pack;
    }
}
