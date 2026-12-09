package Character.Pack;

import Character.Creature.Lycanthrop;
import java.util.ArrayList;
import java.util.List;

public class Pack {

    private String name;
    private AlphaPair alphaPair;
    private List<Lycanthrop> lycanthrops;
    private static int packCounter = 0;

    public Pack() {
        this.name = "Meute " + (++packCounter);
        this.lycanthrops = new ArrayList<>();
    }

    public Pack(String name) {
        this.name = name;
        this.lycanthrops = new ArrayList<>();
        packCounter++;
    }

    public void displayCharacteristics() {
        System.out.println("\nMeute : " + name);
        System.out.println("Nombre de lycanthropes : " + lycanthrops.size());
        if (alphaPair != null) {
            System.out.println("Couple alpha : " + alphaPair);
        } else {
            System.out.println("Couple alpha : aucun");
        }
    }

    public void displayLycanthropsCharacteristics() {
        System.out.println("\nMembres de la meute " + name + " :");
        for (Lycanthrop l : lycanthrops) {
            l.displayCharacteristics();
        }
    }

    public void addLycanthrop(Lycanthrop l) {
        if (l != null && !lycanthrops.contains(l)) {
            lycanthrops.add(l);
            l.setPack(this);
        }
    }

    public void removeLycanthrop(Lycanthrop l) {
        if (l != null && lycanthrops.contains(l)) {
            lycanthrops.remove(l);
            if (l.getPack() == this) {
                l.setPack(null);
            }
        }
    }

    public void tryDomination(Lycanthrop aggressor, Lycanthrop target) {
        if (aggressor == null || target == null || aggressor == target) {
            return;
        }
        if (alphaPair != null && target == alphaPair.getFemale()) {
            return;
        }

        double effectiveStrength = aggressor.getStrength() * (1.0 + aggressor.getImpulsivenessFactor());
        if (effectiveStrength < target.getStrength()) {
            return;
        }

        boolean dominated = aggressor.getLevel() > target.getLevel()
                || target.getRank() == Lycanthrop.DominanceRank.OMEGA;

        if (dominated) {
            aggressor.setDominationFactor(aggressor.getDominationFactor() + 1);
            target.setDominationFactor(target.getDominationFactor() - 1);

            Lycanthrop.DominanceRank oldRank = aggressor.getRank();
            aggressor.setRank(target.getRank());
            target.setRank(oldRank);

            System.out.println(aggressor.getName() + " domine " + target.getName());
        } else {
            target.setDominationFactor(target.getDominationFactor() - 1);
            System.out.println(target.getName() + " est agressif envers " + aggressor.getName());
        }
    }

    public void formAlphaPair(Lycanthrop maleAlpha) {
        if (maleAlpha == null) {
            return;
        }

        Lycanthrop bestFemale = null;
        for (Lycanthrop l : lycanthrops) {
            if ("F".equalsIgnoreCase(l.getGender()) && l.getAgeCategory() == Lycanthrop.AgeCategory.ADULT) {
                if (bestFemale == null || l.getLevel() > bestFemale.getLevel()) {
                    bestFemale = l;
                }
            }
        }

        if (bestFemale != null) {
            Lycanthrop oldFemale = (alphaPair != null) ? alphaPair.getFemale() : null;

            this.alphaPair = new AlphaPair(maleAlpha, bestFemale);
            maleAlpha.setRank(Lycanthrop.DominanceRank.ALPHA);
            bestFemale.setRank(Lycanthrop.DominanceRank.ALPHA);

            if (oldFemale != null && oldFemale != bestFemale) {
                oldFemale.setRank(maleAlpha.getRank());
            }
        }
    }

    public void becomeSolitary(Lycanthrop l) {
        if (l != null && lycanthrops.contains(l)) {
            removeLycanthrop(l);
            l.setRank(null);
            System.out.println(l.getName() + " devient solitaire");
        }
    }

    public static Pack createPackFromSolitaries(List<Lycanthrop> solitaries) {
        Lycanthrop male = null;
        Lycanthrop female = null;

        for (Lycanthrop l : solitaries) {
            if (l.getPack() == null) {
                if ("M".equalsIgnoreCase(l.getGender()) && male == null) {
                    male = l;
                } else if ("F".equalsIgnoreCase(l.getGender()) && female == null) {
                    female = l;
                }
            }
        }

        if (male != null && female != null) {
            Pack newPack = new Pack();
            newPack.addLycanthrop(male);
            newPack.addLycanthrop(female);
            newPack.formAlphaPair(male);
            newPack.declareOmegas();
            System.out.println("Nouvelle meute creee : " + newPack.getName());
            return newPack;
        }
        return null;
    }

    public void createHierarchy(List<Lycanthrop> members) {
        lycanthrops.clear();
        for (Lycanthrop l : members) {
            addLycanthrop(l);
        }

        Lycanthrop bestMale = null;
        for (Lycanthrop l : lycanthrops) {
            if ("M".equalsIgnoreCase(l.getGender()) && l.getAgeCategory() == Lycanthrop.AgeCategory.ADULT) {
                if (bestMale == null || l.getStrength() > bestMale.getStrength()) {
                    bestMale = l;
                }
            }
        }

        formAlphaPair(bestMale);
        declareOmegas();
    }

    public void reproduce() {
        if (alphaPair != null) {
            alphaPair.reproduce(this);
        }
    }

    public void naturallyDecreaseRanks() {
        for (Lycanthrop l : lycanthrops) {
            if (l.getDominationFactor() < -5 && l.getRank() != null && l.getRank() != Lycanthrop.DominanceRank.OMEGA) {
                int nextRank = l.getRank().ordinal() + 1;
                if (nextRank < Lycanthrop.DominanceRank.values().length) {
                    l.setRank(Lycanthrop.DominanceRank.values()[nextRank]);
                }
            }
        }
    }

    public void declareOmegas() {
        if (lycanthrops.isEmpty()) {
            return;
        }

        int totalStrength = 0;
        for (Lycanthrop l : lycanthrops) {
            totalStrength += l.getStrength();
        }
        double averageStrength = (double) totalStrength / lycanthrops.size();

        for (Lycanthrop l : lycanthrops) {
            if (l.getAgeCategory() == Lycanthrop.AgeCategory.ADULT
                    && l.getStrength() < averageStrength
                    && l.getRank() != Lycanthrop.DominanceRank.ALPHA) {
                l.setRank(Lycanthrop.DominanceRank.OMEGA);
            }
        }
    }

    public String getName() {
        return name;
    }

    public AlphaPair getAlphaPair() {
        return alphaPair;
    }

    public List<Lycanthrop> getLycanthrops() {
        return lycanthrops;
    }
}