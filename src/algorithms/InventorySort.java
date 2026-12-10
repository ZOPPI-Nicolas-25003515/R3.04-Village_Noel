package strategy;

import java.util.ArrayList;
import java.util.Comparator;
import food.Food;

public class InventorySortStrategy implements Strategy<ArrayList<Food.FoodType>,Void>{
    InventorySortStrategy st;

    public Void execute(ArrayList<Food.FoodType> s) {
        Comparator<Integer> comp = (a, b) -> Integer.compare(b, a);

        int n = s.size();
        if (n < 2) return null;

        int pivot = s.getFirst().getNutritionalValue();
        ArrayList<Food.FoodType> l = new ArrayList<Food.FoodType>();
        ArrayList<Food.FoodType> e = new ArrayList<Food.FoodType>();
        ArrayList<Food.FoodType> g = new ArrayList<Food.FoodType>();

        while (!s.isEmpty()) {
            Food.FoodType element = s.removeLast();
            int c = comp.compare(element.getNutritionalValue(), pivot);
            if (c < 0) {
                l.addFirst(element);
            } else if (c == 0) {
                e.addFirst(element);
            } else {
                g.addFirst(element);
            }
        }

        st = new InventorySortStrategy();
        st.execute(l);
        st = new InventorySortStrategy();
        st.execute(g);

        while (!g.isEmpty()) {
            s.addFirst(g.removeLast());
        }

        while (!e.isEmpty()){
            s.addFirst(e.removeLast());
        }

        while (!l.isEmpty()) {
            s.addFirst(l.removeLast());
        }
        return null;
    }
}
