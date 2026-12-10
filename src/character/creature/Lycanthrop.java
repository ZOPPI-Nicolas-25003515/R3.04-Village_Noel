package character.creature;

import character.pack.Pack;
import character.humanoid.Humanoid;
import building.Building;
import character.Character;

import java.util.ArrayList;
import java.util.List;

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
    private Building building;
    private static final List<Lycanthrop> ALL_LYCANTHROPS = new ArrayList<>();

    public Lycanthrop(String name, Character.Gender gender, int age) {
        super(name, gender, age);
        this.ageCategory = AgeCategory.ADULT;
        this.strength = 10;
        this.dominationFactor = 0;
        this.rank = DominanceRank.OMEGA;
        this.impulsivenessFactor = 0.5;
        this.pack = null;
        computeLevel();
        ALL_LYCANTHROPS.add(this);
    }

    public Lycanthrop(String name, Character.Gender gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.ageCategory = AgeCategory.ADULT;
        this.strength = 10;
        this.dominationFactor = 0;
        this.rank = DominanceRank.OMEGA;
        this.impulsivenessFactor = 0.5;
        this.pack = null;
        computeLevel();
        ALL_LYCANTHROPS.add(this);
    }

    public Lycanthrop(String name, Character.Gender gender, int age, DominanceRank rank) {
        this(name, gender, age);
        this.rank = (rank != null) ? rank : DominanceRank.OMEGA;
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

    public void howl(Howl.HowlType type) {
        howl(type, true, null);
    }

    private void howl(Howl.HowlType type, boolean allowReply, Lycanthrop replyTarget) {
        if (!isAlive() || type == null) {
            return;
        }
        Howl howl = new Howl(this, type);
        howl.displayCharacteristics();
        broadcastHowl(howl, allowReply, replyTarget);
    }

    private void broadcastHowl(Howl howl, boolean allowReply, Lycanthrop replyTarget) {
        for (Lycanthrop target : ALL_LYCANTHROPS) {
            if (target != this && target.isAlive()) {
                if (replyTarget == null || target == replyTarget) {
                    target.hearHowl(howl, allowReply);
                }
            }
        }
    }

    public void hearHowl(Howl howl) {
        hearHowl(howl, true);
    }

    private void hearHowl(Howl howl, boolean allowReply) {
        if (!isAlive() || howl == null || howl.getSender() == this) {
            return;
        }
        System.out.println(getName() + " entend un hurlement :");
        howl.displayCharacteristics();

        if (!allowReply) {
            return;
        }

        Lycanthrop sender = howl.getSender();
        Howl.HowlType type = howl.getType();

        if (type == Howl.HowlType.PACK_AFFILIATION) {
            if (this.pack != null && this.pack == sender.getPack()) {
                howl(Howl.HowlType.PACK_AFFILIATION, false, null);
            } else if (this.pack != null && this.pack != sender.getPack() && Math.random() < 0.5) {
                howl(Howl.HowlType.PACK_AFFILIATION, false, null);
            }
        } else if (type == Howl.HowlType.DOMINATION) {
            Howl.HowlType responseType = (this.level < sender.getLevel())
                    ? Howl.HowlType.SUBMISSION
                    : Howl.HowlType.AGGRESSION;
            howl(responseType, false, sender);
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
        if (!isAlive()) {
            return;
        }
        System.out.println(getName() + " se transforme en humain.");

        if (pack != null) {
            double leaveChance = 1.0 - (level / 30.0);
            if (leaveChance < 0.1) {
                leaveChance = 0.1;
            }
            if (leaveChance > 0.9) {
                leaveChance = 0.9;
            }

            if (Math.random() < leaveChance) {
                Pack oldPack = pack;
                if (building != null && building.getPresent() != null) {
                    building.getPresent().remove(this);
                }
                setAlive(false);
                rank = null;
                building = null;
                System.out.println(getName() + " quitte sa meute et son enclos (équivalent à la mort du lycanthrope).");
                oldPack.handleHumanDeparture(this);
            } else {
                System.out.println(getName() + " reste dans la meute malgré sa transformation.");
            }
        }
    }

    @Override
    public String toString() {
        return "\nEspèce : Lycanthrope" + super.toString();
    }

    public void devoure(Humanoid humanoid, Building building) {
        if (this.getHungerIndicator() <= 65) {
            humanoid.setAlive(false);
            this.setHungerIndicator(this.getHungerIndicator() + 50);
            this.setChristmasIndicator(this.getChristmasIndicator() + 10);
            System.out.println(this.getName() + " a dévoré " + humanoid.getName() + " !\n");
            for (int i = 0; i < building.getPresent().size(); ++i) {
                if (building.getPresent().get(i) instanceof Humanoid humanoidtest) {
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

    public void moveToArea(Building newArea) {
        this.building = newArea;
        System.out.println(getName() + " se déplace vers " + (newArea != null ? newArea.getName() : "aucun endroit"));
    }

    public Building getArea() {
        return building;
    }

    public void setArea(Building building) {
        this.building = building;
    }
}