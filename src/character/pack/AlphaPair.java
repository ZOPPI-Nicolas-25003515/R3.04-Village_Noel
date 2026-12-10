package character.pack;

import character.creature.Lycanthrop;
import character.Character;
import java.util.ArrayList;
import java.util.List;

public class AlphaPair {

    private Lycanthrop male;
    private Lycanthrop female;

    public AlphaPair(Lycanthrop male, Lycanthrop female) {
        this.male = male;
        this.female = female;
    }

    public void displayCharacteristics() {
        System.out.println(toString());
    }

    public List<Lycanthrop> reproduce(Pack pack) {
        List<Lycanthrop> offspring = new ArrayList<>();
        if (pack == null || male == null || female == null || !male.isAlive() || !female.isAlive()) {
            return offspring;
        }

        boolean hasGamma = false;
        for (Lycanthrop member : pack.getLycanthrops()) {
            if (member.getRank() == Lycanthrop.DominanceRank.GAMMA) {
                hasGamma = true;
                break;
            }
        }

        Lycanthrop.DominanceRank bornRank = hasGamma
                ? Lycanthrop.DominanceRank.GAMMA
                : Lycanthrop.DominanceRank.OMEGA;

        int litterSize = (int) (Math.random() * 7) + 1;
        for (int i = 1; i <= litterSize; i++) {
            Character.Gender gender = (Math.random() < 0.5) ? Character.Gender.Men : Character.Gender.Women;
            Lycanthrop child = new Lycanthrop("Petit_" + i, gender, 0, bornRank);
            child.setAgeCategory(Lycanthrop.AgeCategory.YOUNG);
            pack.addLycanthrop(child);
            offspring.add(child);
        }
        System.out.println("Naissance de " + litterSize + " petits lycanthropes dans la meute " + pack.getName());
        return offspring;
    }

    @Override
    public String toString() {
        String maleName = (male != null) ? male.getName() : "Aucun";
        String femaleName = (female != null) ? female.getName() : "Aucun";
        return "Male α : " + maleName + " / Femelle α : " + femaleName;
    }

    public Lycanthrop getMale() {
        return male;
    }

    public Lycanthrop getFemale() {
        return female;
    }
}