package Character.Humanoid;
import Character.Worker;
import Character.Fun;
import Area.Area;


public class ElfPostMan extends Humanoid implements Worker {
    private boolean isWorking = false;

    public ElfPostMan(String name, String gender, int age) {
        super(name, gender, age);
    }

    public ElfPostMan(String name, String gender, int age, int fatigueIndicator, int hungerIndicator, int christmasIndicator) {
        super(name, gender, age, fatigueIndicator, hungerIndicator, christmasIndicator);
    }



    public boolean isWorking() {
        return isWorking;
    }



    public void setWorking(boolean working) {
        isWorking = working;
    }



    @Override
    public String toString() {
        return "Espèce : Elfe postier\n" +
                "\nTravaille : " + isWorking() +
                super.toString();
    }

    public void work(Area area) {
        if (area instanceof Post) {
            this.setWorking(true);
        }
    }

    public void stopWork() {
        this.setWorking(false);
    }
}
