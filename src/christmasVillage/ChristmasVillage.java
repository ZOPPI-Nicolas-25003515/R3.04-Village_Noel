package christmasVillage;

import building.*;
import character.creature.Lycanthrop;
import character.humanoid.Imp;
import game.GameControl;
import santaClaus.SantaClaus;
import java.util.ArrayList;
import prank.Prank;
import game.Simulation;
import character.Character;
import building.Workshop;

public class ChristmasVillage {
    private static SantaClaus santaClaus = new SantaClaus();
    private static Graveyard graveyard = new Graveyard("Cimetière",50,50,Building.Cleanliness.BAD);
    private int capacity = 100;
    private int surface = 200;
    private static ArrayList<Character> outsideCharacters = new ArrayList<Character>();
    private static ArrayList<Building> buildings = new ArrayList<Building>();

    public int getCapacity() {
        return capacity;
    }

    public int getSurface() {
        return surface;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }



    public void setSurface(int surface) {
        this.surface = surface;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }



    static void main(String[] args) {
        Simulation s = new Simulation(buildings,santaClaus,graveyard);
        Thread thread1 = new Thread(s);
        Thread thread2 = new Thread(new GameControl(santaClaus,buildings));

        Cottage cottage = new Cottage("Châlet 1",40,15, Building.Cleanliness.BAD, Cottage.Gender.Man);
        Cottage cottage2 = new Cottage("Châlet 2",40,15, Building.Cleanliness.BAD, Cottage.Gender.Woman);

        ClockTower clockTower = new ClockTower("Tour de l'horloge",30,30,Building.Cleanliness.BAD);
        Confectionery confectionery = new Confectionery("Confiserie",30,30,Building.Cleanliness.BAD);
        Enclosure enclosureL = new Enclosure("Enclos de lycanthrope",30,30,Building.Cleanliness.BAD);
        PlayingArea playingArea = new PlayingArea("Zone de jeu",30,30,Building.Cleanliness.BAD);
        PostOffice post = new PostOffice("Office de poste",30,30,Building.Cleanliness.BAD);
        ToyShop toyShop = new ToyShop("Magasin de jouets",30,30,Building.Cleanliness.BAD);
        Workshop workshop = new Workshop("Atelier de fabrication",30,30,Building.Cleanliness.BAD);

        cottage.addPresent(new Imp("miguel","m",39, Prank.PrankType.ROLLED_TOILET_PAPER));
        cottage.addPresent(new Imp("m","m",39, Prank.PrankType.ROLLED_TOILET_PAPER));
        cottage.addPresent(new Imp("mi","m",39, Prank.PrankType.ROLLED_TOILET_PAPER));
        cottage.addPresent(new Imp("mig","m",39, Prank.PrankType.ROLLED_TOILET_PAPER));
        cottage.addPresent(new Imp("migu","m",39, Prank.PrankType.ROLLED_TOILET_PAPER));
        cottage.addPresent(new Lycanthrop("Leny","m",45,20,20,20));

        buildings.add(clockTower);
        buildings.add(confectionery);
        buildings.add(cottage);
        buildings.add(cottage2);
        buildings.add(enclosureL);
        buildings.add(playingArea);
        buildings.add(post);
        buildings.add(toyShop);
        buildings.add(workshop);

        buildings.add(new Confectionery("Confiserie",40,15,Building.Cleanliness.CLEAN));
        thread1.start();
        thread2.start();
    }
}
