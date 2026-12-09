package Character.Pack;

import Character.Creature.Lycanthrop;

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

    public void reproduce(Pack pack) {
        if (pack == null || male == null || female == null) {
            return;
        }
        int litterSize = (int) (Math.random() * 7) + 1;
        for (int i = 0; i < litterSize; i++) {
            String gender = Math.random() < 0.5 ? "M" : "F";
            Lycanthrop young = new Lycanthrop(
                    "Lycanthrop_" + (pack.getLycanthrops().size() + 1),
                    gender,
                    1
            );
            young.setAgeCategory(Lycanthrop.AgeCategory.YOUNG);
            young.setRank(Lycanthrop.DominanceRank.OMEGA);
            pack.addLycanthrop(young);
        }
        System.out.println("Naissance de " + litterSize + " petits lycanthropes dans la meute " + pack.getName());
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