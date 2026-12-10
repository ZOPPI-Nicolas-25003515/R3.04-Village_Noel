package character.humanoid;
import building.Building;
import character.Worker;
import building.Building;
import character.Worker;
import building.PostOffice;


public class ElfPostMan extends Humanoid implements Worker {
    private boolean isWorking = false;

    public ElfPostMan(String name, String gender, int age) {
        super(name, gender, age);
        this.setInventoryCapacity(2);
    }

    public ElfPostMan(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
        this.setInventoryCapacity(2);
    }



    public boolean isWorking() {
        return isWorking;
    }



    public void setWorking(boolean working) {
        isWorking = working;
    }



    @Override
    public String toString() {
        return "\nEspèce : Elfe postier" +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void work(Building building) {
        if (building instanceof PostOffice) this.setWorking(true);
    }

    public void stopWork() {
        this.setWorking(false);
    }
}
