package collections;

import java.util.HashMap;
import java.util.Set;

public class example {
    public static void main() {
        HashMap<Integer,String> h = new HashMap<Integer,String>();
        h.put(2,"Surya");
        h.put(4,"Mugesh");
        h.put(5,"surya");
        h.put(3,"Emmanuel");
        h.put(1,"Punitha");
        System.out.println(h);
        for(Integer key:h.keySet()){
            if(key%2==0){
                System.out.println(key);
            }
        }
        for(String s: h.values()) {
            if (s.toLowerCase().startsWith("s")) {
                System.out.println(s);
            }
        }
    }
}
