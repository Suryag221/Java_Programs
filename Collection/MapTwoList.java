package collections;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class MapTwoList {
    static void main() {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(1);
        a.add(2);
        a.add(3);
        ArrayList<Character> b = new ArrayList<>();
        b.add('A');
        b.add('C');
        b.add('G');
        LinkedHashMap<Integer, Character> map = new LinkedHashMap<>();
        for(int i = 0; i < a.size(); i++) {
            map.put(a.get(i), b.get(i));
        }
        System.out.println(map);
    }
}
