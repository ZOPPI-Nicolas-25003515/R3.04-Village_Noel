package Character.Creature;

public class Howl {

    public enum HowlType {
        PACK_AFFILIATION("appartenance à la meute"),
        DOMINATION("domination"),
        SUBMISSION("soumission"),
        AGGRESSION("agressivité");

        private final String label;

        HowlType(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    private final Lycanthrop sender;
    private final HowlType type;

    public Howl(Lycanthrop sender, HowlType type) {
        this.sender = sender;
        this.type = type;
    }

    public void displayCharacteristics() {
        String senderName = (sender != null) ? sender.getName() : "Inconnu";
        String typeLabel = (type != null) ? type.getLabel() : "Aucun";
        System.out.println("Hurlement -> Émetteur : " + senderName + " | Type : " + typeLabel);
    }

    public Lycanthrop getSender() {
        return sender;
    }

    public HowlType getType() {
        return type;
    }
}