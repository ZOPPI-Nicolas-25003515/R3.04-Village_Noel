package Strategy;

import java.util.ArrayList;
import java.util.Comparator;
import Food.Food;

public class InventorySortStrategy implements Strategy{
    InventorySortStrategy st;
    private final ArrayList<Food.FoodType> s;

    public InventorySortStrategy(ArrayList<Food.FoodType> s) {
        this.s = s;
    }



    public Void execute() {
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

        st = new InventorySortStrategy(l);
        st.execute();
        st = new InventorySortStrategy(g);
        st.execute();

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
