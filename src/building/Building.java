package building;
import character.creature.Creature;
import character.humanoid.Humanoid;
import character.humanoid.PranksterImp;
import character.Character;
import java.util.ArrayList;
import java.util.Random;

import christmasVillage.ChristmasVillage;
import santaClaus.SantaClaus;
import error.Error;

public abstract class Building{
    private ArrayList<Character> present = new ArrayList<Character>();
    private double area;
    private String name;
    private int capacity;
    private Cleanliness state;
    private int nbPresent;
    private boolean isOpen;

    public enum Cleanliness {
        BAD,
        GOOD,
        CLEAN;
    }


    public Building(String name, double area, int capacity, Cleanliness state) {
        this.name = name;
        this.area = area;
        this.capacity = capacity;
        this.state = state;
    }

    public Building(double area, String name, int capacity, Cleanliness state, boolean isOpen) {
        this.area = area;
        this.name = name;
        this.capacity = capacity;
        this.state = state;
        this.isOpen = isOpen;
    }

    public Building(String name, Cleanliness state) {
        this.name = name;
        this.state = state;
    }



    public String getName() {return name;}
    public ArrayList<Character> getPresent() {return present;}
    public int getCapacity() {
        return capacity;
    }
    public double getArea() {return area;}
    public int getNbPresent() {
        return nbPresent;
    }
    public Cleanliness getState() {
        return state;
    }
    public boolean isOpen() {return isOpen;}

    public String getStringCharacter(){
        if (!this.getPresent().isEmpty()){
            StringBuilder str = new StringBuilder();
            for (int i=0; i<this.getPresent().size()-1; i++){
                str.append(this.getPresent().get(i).toString() + '\n');
            }
            return str.toString();
        }
        return "Aucun personnage présent dans le bâtiment.\n";
    }

    public void setArea(double area) {this.area = area;}

    public void setPresent(ArrayList<Character> present) {
        this.present = present;
    }

    public void setNbPresent(int nbPresent) {
        this.nbPresent = nbPresent;
    }

    public void setState(Cleanliness state) {
        this.state = state;
    }

    public String maintenance(){
        if (state == Cleanliness.CLEAN){
            return "Etat du bâtiment : propre";
        } else{
            if (nbPresent == 0){
                return "Netoyage fini !" + '\n' + "Etat du batiment: propre";
            }else{
                return "Nettoyage impossible, personne(s) presente(s)\";";
            }
        }
    }

    @Override
    public String toString() {
        return
                "\nNom : " + name +
                        "\nCapacité : " + capacity +
                        "\nSurface : " + area +
                        "\nEtat : " + state +
                        "\nOuvert : " + isOpen +
                        "\nPersonnages : \n" + this.getPresent().toString() +
                        "\n";
    }

    public void removeDead(SantaClaus santaClaus, Graveyard graveyard) {
        for (int i = 0; i < this.getPresent().size(); ++i) {
            if(!this.getPresent().get(i).isAlive()) santaClaus.moveCharacterInside(this.getPresent().get(i),this,graveyard);
        }
    }

    public void triggerFuneraryEncounter(Creature creature) {
        Random rand = new Random();
        int random;
        for (int i = 0; i < this.getPresent().size(); ++i) {
            if (this.getPresent().get(i) instanceof Humanoid humanoid && humanoid.isAlive()) {
                if (humanoid.isNoisy()) random = rand.nextInt(1, 17);
                else
                if (!humanoid.isActive()) random = rand.nextInt(1, 30);
                else random = rand.nextInt(1, 2);
                if (random == 1)
                    creature.devoure(humanoid, this);
            }
        }
    }

    public void triggerBuildingEvent(Character character) {
        if (character instanceof PranksterImp pranksterImp)
            pranksterImp.makePrank(this);
        Random random = new Random();
        int rand;
        if (!character.isActive() && character.getFatigueIndicator() > 70) {
            rand = random.nextInt(1,5);
            if (rand == 1) {
                character.setActive(true);
                System.out.println("\n" + character.getName() + " s'est réveillé !");
            }
        }
    }

    public void triggerDirtying () {
        Random rand = new Random();
        int random = rand.nextInt(1, 8);
        if (random == 1) {
            switch (this.getState()) {
                case Building.Cleanliness.CLEAN -> this.setState(Building.Cleanliness.GOOD);
                case Building.Cleanliness.GOOD -> this.setState(Building.Cleanliness.BAD);
            }
        }
    }

    public void addPresent(Character present) throws Error {
        ArrayList<Character> temp = this.getPresent();
        temp.add(present);
        this.setPresent(temp);
        this.setNbPresent(getNbPresent()+1);
    }

    public void updateBuilding(ChristmasVillage village) {
        for (int i = 0; i < this.getPresent().size(); ++i) {
            if (this.getPresent().get(i) instanceof Creature creature) {
                this.triggerFuneraryEncounter(creature);
            }
        }
        this.removeDead(village.getSantaClaus(),village.getGraveyard());
        for (int i = 0; i < this.getPresent().size(); ++i) {
            this.triggerBuildingEvent(this.getPresent().get(i));
            this.getPresent().get(i).updateCharacter();
        }
        this.triggerDirtying();
    }
}
