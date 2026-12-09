import Building.Building;
import Building.Graveyard;
import Character.Humanoid.Imp;
import ChristmasVillage.ChristmasVillage;
import Building.SantaHouse;
import Building.Cottage;
import Prank.Prank;
import SantaClaus.SantaClaus;

import java.util.ArrayList;


public class Main {
    public static void main (String[] args) {
        Graveyard graveyard = new Graveyard (20,100, Building.Cleanliness.CLEAN);
        SantaHouse santaHouse = new SantaHouse(20,Building.Cleanliness.CLEAN);
        SantaClaus santaClaus = new SantaClaus();
        Imp miguel = new Imp("miguel","m",39, Prank.PrankType.ROLLED_TOILET_PAPER);
        Imp a = new Imp("m","m",39, Prank.PrankType.ROLLED_TOILET_PAPER);
        Imp b = new Imp("mi","m",39, Prank.PrankType.ROLLED_TOILET_PAPER);
        Imp c = new Imp("mig","m",39, Prank.PrankType.ROLLED_TOILET_PAPER);
        Imp d = new Imp("migu","m",39, Prank.PrankType.ROLLED_TOILET_PAPER);

        Cottage cottage = new Cottage(40,15, Building.Cleanliness.BAD);
        Cottage cottage1 = new Cottage(40,12, Building.Cleanliness.BAD);
        cottage.addPresent(miguel);
        cottage.addPresent(a);
        cottage.addPresent(b);
        cottage.addPresent(c);
        cottage.addPresent(d);

        ArrayList<Building> buildings = new ArrayList<Building>();
        buildings.add(cottage);
        buildings.add(cottage1);
        ChristmasVillage christmas = new ChristmasVillage(santaClaus,graveyard,800,800,buildings);
        christmas.Game();
    }
}
