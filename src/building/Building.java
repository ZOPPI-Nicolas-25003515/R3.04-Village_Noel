package Building;
import Character.Creature.Creature;
import Character.Humanoid.PranksterImp;
import Strategy.Strategy;
import Strategy.RemoveDeadStrategy;
import Strategy.CleanStrategy;
import java.util.Random;
import Area.Area;
import SantaClaus.SantaClaus;
import Strategy.FuneraryEncounterStrategy;

public class Building extends Area{
    private int capacity;
    private int surface;
    private Cleanliness state;
    private int nbPresent;
    private Strategy strategy;
    private boolean isOpen;

    public enum Cleanliness {
        BAD,
        GOOD,
        CLEAN;
    }
    
    public Building(int area, int capacity, Cleanliness state, String name){
        super(name);
        this.state = state;
        this.nbPresent = 0;
    }

    public int getCapacity() {
        return capacity;
    }
    public int getSurface() {
        return surface;
    }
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

    public void setNbPresent(int nbPresent) {
        this.nbPresent = nbPresent;
    }

    public void setState(Cleanliness state) {
        this.state = state;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public String maintenance(){
        if (state == Cleanliness.CLEAN){
            return "Etat du bâtiment: CLEAN";
        } else{
            if (nbPresent == 0){
                return "Netoyage fini" + '\n' + "Etat du batiment: CLEAN";
            }else{
                return "Nettoyage impossible, personne(s) presente(s)\";";
            }
        }
    }

    @Override
    public String toString() {
        return "Building{" +
                "capacity=" + capacity +
                ", surface=" + surface +
                ", state=" + state +
                ", nbPresent=" + nbPresent +
                ", strategy=" + strategy +
                ", isOpen=" + isOpen +
                '}';
    }

    public void launchStrategy(Object o) {
        strategy.execute(o);
    }

    public void updateBuilding(Graveyard graveyard,SantaClaus santaClaus) {
        Random rand = new Random();
        int random;
        Strategy st;
        st = new FuneraryEncounterStrategy(this);
        this.setStrategy(st);
        for (int i = 0; i < this.getPresent().size(); ++i) {
            if (this.getPresent().get(i) instanceof Creature creature)
                this.launchStrategy(creature);
        }
        st = new RemoveDeadStrategy(graveyard,santaClaus);
        this.setStrategy(st);
        this.launchStrategy(this);
        st = new CleanStrategy();
        this.setStrategy(st);
        this.launchStrategy(this);
        for (int i = 0; i < this.getPresent().size(); ++i) {
            if (this.getPresent().get(i) instanceof PranksterImp pranksterImp)
                pranksterImp.makePrank(this);
            this.getPresent().get(i).updateCharacter();
        }

    }
}
