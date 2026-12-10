package Character.Pack;

import Character.Creature.Lycanthrop;
import Area.Area;
import java.util.ArrayList;
import java.util.List;
import Character.Creature.Howl;

public class Pack {

    private String name;
    private AlphaPair alphaPair;
    private List<Lycanthrop> lycanthrops;
    private static int packCounter = 0;
    private Area area;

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

    public void handleHumanDeparture(Lycanthrop departed) {
        if (departed == null) {
            return;
        }
        removeLycanthrop(departed);

        if (alphaPair != null && (departed == alphaPair.getMale() || departed == alphaPair.getFemale())) {
            this.alphaPair = null;
            System.out.println(name + " est perturbée par le départ (la mort) de " + departed.getName() + " (le couple α n'est plus).");
        } else {
            System.out.println(name + " est perturbée par le départ (la mort) de " + departed.getName());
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
            boolean wasAlphaMale = (alphaPair != null
                    && target == alphaPair.getMale()
                    && "M".equalsIgnoreCase(aggressor.getGender()));

            aggressor.setDominationFactor(aggressor.getDominationFactor() + 1);
            target.setDominationFactor(target.getDominationFactor() - 1);

            if (wasAlphaMale) {
                handleAlphaMaleDominated(aggressor);
            } else {
                Lycanthrop.DominanceRank oldRank = aggressor.getRank();
                aggressor.setRank(target.getRank());
                target.setRank(oldRank);
            }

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

    public void handleAlphaMaleDominated(Lycanthrop newMaleAlpha) {
        if (newMaleAlpha == null || alphaPair == null) {
            return;
        }
        Lycanthrop oldMale = alphaPair.getMale();
        Lycanthrop oldFemale = alphaPair.getFemale();
        Lycanthrop.DominanceRank formerMaleRank = (oldMale != null) ? oldMale.getRank() : Lycanthrop.DominanceRank.BETA;

        Lycanthrop bestFemale = null;
        for (Lycanthrop l : lycanthrops) {
            if (l.isAlive() && "F".equalsIgnoreCase(l.getGender()) && l.getAgeCategory() == Lycanthrop.AgeCategory.ADULT) {
                if (bestFemale == null || l.getLevel() > bestFemale.getLevel()) {
                    bestFemale = l;
                }
            }
        }

        if (bestFemale != null) {
            this.alphaPair = new AlphaPair(newMaleAlpha, bestFemale);
            newMaleAlpha.setRank(Lycanthrop.DominanceRank.ALPHA);
            bestFemale.setRank(Lycanthrop.DominanceRank.ALPHA);

            if (oldFemale != null && oldFemale != bestFemale) {
                oldFemale.setRank(formerMaleRank);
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

    public static Pack createPackFromSolitaries(List<Lycanthrop> solitaries, List<Pack> existingPacks) {
        if (solitaries == null) {
            return null;
        }

        for (Lycanthrop candidateMale : solitaries) {
            if (candidateMale.getPack() != null
                    || !"M".equalsIgnoreCase(candidateMale.getGender())
                    || candidateMale.getArea() == null) {
                continue;
            }

            Area targetArea = candidateMale.getArea();
            if (hasPackAtArea(existingPacks, targetArea)) {
                continue;
            }

            for (Lycanthrop candidateFemale : solitaries) {
                if (candidateFemale != candidateMale
                        && candidateFemale.getPack() == null
                        && "F".equalsIgnoreCase(candidateFemale.getGender())
                        && targetArea.equals(candidateFemale.getArea())) {

                    Pack newPack = new Pack();
                    newPack.setArea(targetArea);
                    newPack.addLycanthrop(candidateMale);
                    newPack.addLycanthrop(candidateFemale);
                    newPack.formAlphaPair(candidateMale);
                    newPack.declareOmegas();
                    System.out.println("Nouvelle meute créée : " + newPack.getName() + " à l'endroit " + targetArea.getName() + ".");
                    return newPack;
                }
            }
        }
        return null;
    }

    private static boolean hasPackAtArea(List<Pack> existingPacks, Area targetArea) {
        if (existingPacks == null || targetArea == null) {
            return false;
        }
        for (Pack p : existingPacks) {
            if (p != null && targetArea.equals(p.getArea())) {
                return true;
            }
        }
        return false;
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
            Lycanthrop.DominanceRank currentRank = l.getRank();
            if (l.getDominationFactor() < -5
                    && currentRank != null
                    && currentRank != Lycanthrop.DominanceRank.OMEGA
                    && !isLastOfGenderWithRank(l, currentRank)) {
                int nextOrdinal = currentRank.ordinal() + 1;
                if (nextOrdinal < Lycanthrop.DominanceRank.values().length) {
                    l.setRank(Lycanthrop.DominanceRank.values()[nextOrdinal]);
                }
            }
        }
    }


    private boolean isLastOfGenderWithRank(Lycanthrop target, Lycanthrop.DominanceRank rank) {
        int count = 0;
        for (Lycanthrop l : lycanthrops) {
            if (l.getRank() == rank
                    && l.getGender() != null
                    && l.getGender().equalsIgnoreCase(target.getGender())) {
                count++;
                if (count > 1) {
                    return false;
                }
            }
        }
        return count == 1;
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

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public static void main(String[] args) {
        Area a1 = new Area("Zone1");
        Pack p1 = new Pack("Pack1");
        p1.setArea(a1);

        Lycanthrop lyc1 = new Lycanthrop("Lyc1", "M", 6);
        lyc1.setStrength(18);
        Lycanthrop lyc2 = new Lycanthrop("Lyc2", "F", 5);
        lyc2.setStrength(16);
        Lycanthrop lyc3 = new Lycanthrop("Lyc3", "M", 4);
        lyc3.setStrength(14);

        p1.createHierarchy(List.of(lyc1, lyc2, lyc3));
        p1.displayCharacteristics();

        lyc1.howl(Howl.HowlType.PACK_AFFILIATION);
        p1.tryDomination(lyc3, lyc2);
        p1.reproduce();
        lyc1.transformIntoHuman();

        p1.displayCharacteristics();
    }
}