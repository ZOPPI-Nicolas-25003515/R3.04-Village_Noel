package christmasVillage;

import building.*;
import character.creature.Lycanthrop;
import character.creature.NorthSpirit;
import character.humanoid.Child;
import character.humanoid.ElfPostMan;
import character.humanoid.Fairy;
import character.humanoid.Imp;
import error.Error;
import game.GameControl;
import santaClaus.SantaClaus;
import java.util.ArrayList;
import prank.Prank;
import game.Simulation;
import character.Character;
import building.WorkShop;
import character.Character;
import character.Character;
import building.MageSchool;

public class ChristmasVillage {
    public static SantaClaus santaClaus = new SantaClaus();
    public static Graveyard graveyard = new Graveyard();
    public int capacity = 100;
    public double area = 500.0;
    public static final ArrayList<Character> outsideCharacters = new ArrayList<Character>();
    private static final ArrayList<Building> buildings = new ArrayList<Building>();

    public int getCapacity() {
        return capacity;
    }

    public double getArea() {
        return area;
    }

    public ArrayList<Building> getBuildings() {
        return buildings;
    }

    public static SantaClaus getSantaClaus() {
        return santaClaus;
    }

    public static Graveyard getGraveyard() {
        return graveyard;
    }



    public void setArea(double area) {
        this.area = area;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }



    void main(String[] args) throws Error {
        Simulation s = new Simulation(this);
        Thread thread1 = new Thread(s);
        Thread thread2 = new Thread(new GameControl(this));

        Cottage cottage1 = new Cottage("Châlet M",40,15, Building.Cleanliness.BAD, Character.Gender.Men);
        Cottage cottage2 = new Cottage("Châlet F",40,15, Building.Cleanliness.BAD, Character.Gender.Women);

        ClockTower clockTower = new ClockTower();
        Confectionery confectionery = new Confectionery("Confiserie",30,30,Building.Cleanliness.BAD);
        PlayingArea playingArea = new PlayingArea("Zone de jeu",30,30,Building.Cleanliness.BAD);
        PostOffice post = new PostOffice("Office de poste",30,30,Building.Cleanliness.BAD);
        ToyShop toyShop = new ToyShop("Magasin de jouets",30,30,Building.Cleanliness.BAD);
        MageSchool mageschool = new MageSchool("Ecole de magie",30,30,Building.Cleanliness.BAD);
        Reserve reserve = new Reserve("Réserve",Building.Cleanliness.BAD,5,5);
        WorkShop workShop = new WorkShop("Atelier de fabrication",30,30,Building.Cleanliness.BAD);
        Enclosure enclosure1 = new Enclosure("Enclos de lycanthropes",Building.Cleanliness.CLEAN);
        Enclosure enclosure2 = new Enclosure("Enclos d'esprits du nord",Building.Cleanliness.CLEAN);
        Enclosure enclosure3 = new Enclosure("Enclos de rennes",Building.Cleanliness.CLEAN);
        Enclosure enclosure4 = new Enclosure("Enclos de bonshommes de neige",Building.Cleanliness.CLEAN);
        Enclosure enclosure5 = new Enclosure("Enclos de feux-follets",Building.Cleanliness.CLEAN);
        Enclosure enclosure6 = new Enclosure("Enclos de Yétis",Building.Cleanliness.CLEAN);

        cottage1.addPresent(new Imp("Miguel",Character.Gender.Men,89));
        cottage2.addPresent(new Imp("Miguella",Character.Gender.Women,45));
        cottage1.addPresent(new Imp("Migwel",Character.Gender.Men,5));

        cottage2.addPresent(new Fairy("Albertine",Character.Gender.Women,75273));
        cottage2.addPresent(new Fairy("Albertina",Character.Gender.Women,672179519));
        cottage1.addPresent(new ElfPostMan("Postier",Character.Gender.Men,745725765));

        cottage1.addPresent(new Child("John Cena",Character.Gender.Men,50));
        cottage2.addPresent(new Child("Tamaki",Character.Gender.Women,4));
        cottage2.addPresent(new Child("Maruzenski",Character.Gender.Women,21));

        enclosure1.addPresent(new Lycanthrop("Leny",Character.Gender.Men,20));
        enclosure1.addPresent(new Lycanthrop("Lena",Character.Gender.Women,20));

        enclosure2.addPresent(new NorthSpirit("I",Character.Gender.Men,20));
        enclosure2.addPresent(new NorthSpirit("H",Character.Gender.Men,20));


        buildings.add(clockTower);
        buildings.add(confectionery);
        buildings.add(cottage1);
        buildings.add(cottage2);
        buildings.add(enclosure1);
        buildings.add(playingArea);
        buildings.add(post);
        buildings.add(toyShop);
        buildings.add(workShop);
        buildings.add(workShop);

        buildings.add(new Confectionery("Confiserie",40,15,Building.Cleanliness.CLEAN));
        thread1.start();
        thread2.start();
    }
}
