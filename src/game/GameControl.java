package game;

import building.Building;
import building.Graveyard;
import character.Character;
import christmasVillage.ChristmasVillage;
import santaClaus.SantaClaus;
import strategy.Strategy;

import javax.xml.transform.Source;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class GameControl implements Runnable{
    private ChristmasVillage village;


    public GameControl(ChristmasVillage village) {
        this.village = village;
    }

    public Building searchBuilding(String name) throws ClassNotFoundException {
        for (int i = 0; i<village.getBuildings().size(); ++i) {
            if (name .equals(village.getBuildings().get(i).getName())){
                return village.getBuildings().get(i);
            }
        }
        throw new ClassNotFoundException();
    }

    public Character searchCharacter(String name, Building b) throws ClassNotFoundException {
        for (int i = 0; i < b.getPresent().size(); ++i) {
            if (name .equals(b.getPresent().get(i).getName())){
                return b.getPresent().get(i);
            }
        }
        throw new ClassNotFoundException();
    }

    public void run() {
        String in;
        Building bStart;
        Building bEnd;
        Character c;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1 pour examiner un bâtiment," +
                    "\n2 pour demander l'entretien d'un bâtiment," +
                    "\n3 pour transférer un personnage vers un autre bâtiment," +
                    "\n4 pour afficher la liste des bâtiments");
            while (true) {
                in = scanner.nextLine();
                if (Objects.equals(in, "1")) {
                    System.out.println("\nEntrez le nom exact du bâtiment");
                    in = scanner.nextLine();
                    try {
                        System.out.println("\n" + searchBuilding(in).toString());
                    } catch (ClassNotFoundException e) {
                        System.out.println("\nAucun bâtiment ne correspond à l'entrée.");
                    }
                    break;
                }
                if (Objects.equals(in, "2")) {
                    System.out.println("\nEntrez le nom exact du bâtiment");
                    in = scanner.nextLine();
                    try {
                        searchBuilding(in).maintenance();
                    } catch (ClassNotFoundException e) {
                        System.out.println("\nAucun bâtiment ne correspond à l'entrée.");
                    }
                    break;
                }
                if (Objects.equals(in, "3")) {
                    System.out.println("\nEntrez le nom exact du bâtiment d'origine");
                    in = scanner.nextLine();
                    try {
                        bStart = searchBuilding(in);
                        System.out.println("\nEntrez le nom exact du personnage");
                        in = scanner.nextLine();
                        try {
                            c = searchCharacter(in,bStart);
                            System.out.println("\nEntrez le nom exact du bâtiment destination");
                            in = scanner.nextLine();
                            try {
                                bEnd = searchBuilding(in);
                                village.getSantaClaus().moveCharacterInside(c,bStart,bEnd);
                            }
                            catch (ClassNotFoundException e) {
                                System.out.println("\nAucun bâtiment ne correspond à l'entrée.");
                            }
                            break;
                        } catch (ClassNotFoundException e) {
                            System.out.println("\nAucun personnage ne correspond à l'entrée.");
                        }
                        break;
                    } catch (ClassNotFoundException e) {
                        System.out.println("\nAucun bâtiment ne correspond à l'entrée.");
                    }
                    break;
                }
                if (Objects.equals(in, "4")) {
                    System.out.println(village.getBuildings().toString());
                    break;
                }
                if (Objects.equals(in, "5")) break;
            }
        }


    }
}
