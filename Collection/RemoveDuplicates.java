package collections;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class RemoveDuplicates {
    static void main() {
//        LinkedList<Integer> list = new LinkedList();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(2);
//        list.add(1);
//        list.add(4);
//
//        LinkedHashSet set = new LinkedHashSet();
//        for(Integer i : list){
//            set.add(i);
//        }
//        System.out.println(set);

        int[] a = {10,20,30,20,10,40};
        System.out.println(Arrays.toString(a));
        Integer[] b = new Integer[a.length];
        for (int i = 0; i < a.length; i++) {
            b[i] = a[i];
        }
        LinkedHashSet set = new LinkedHashSet(Arrays.asList(b));
        System.out.println(set);
    }
}
