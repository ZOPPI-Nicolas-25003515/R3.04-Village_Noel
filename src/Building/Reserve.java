package Building;

import Error.Error;
import Character.Character;

public class Reserve extends Building {
    
    private int stock;

    /**
     * Constructeur de Reserve.
     * @param area : double représente la surface du bâtiment.
     * @param capacity : integer qui représente la capacité maximun du bâtiment.
     * @param state : Cleanliness (BAD, GOOD or CLEAN) définissant la propreté du bâtiment.
     */
    public Reserve(double area, int capacity, Cleanliness state){
        super(area, capacity, state, "Réserve");
        this.stock = 100;
    }



    /** 
     * Renvoie le stocs encore present dans la boutique
     * @return stock de type integer
    */
    public int getStock() {
        return stock;
    }



    /**
     * Mets le stoc du magasin sur la jauge définit en entiers.
     * @param stock integer
     */
    public void setStock(int stock) {
        this.stock = stock;
    }



    @Override 
    /**
     * Interdit l'ajout d'un personnage au bâtiment
     * @param present Personnage de type Character.
     * @throws Error renvoie une erreur si un personnage y est mis.
     */
    public void addPresent(Character present) throws Error{
        throw new Error("Aucun personnage ne peut rentrer dans la réserve.");
    }
}
