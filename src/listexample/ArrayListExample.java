package listexample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {
        //wrapper class
        // int a = null; it doesn't allow
        //Integer b = null;

        //declare a arrayList
       List<Integer> l1 = new ArrayList<Integer>();

       //add
        l1.add(1);
        l1.add(20);
        l1.add(58);
        l1.add(3);
        l1.add(38);
        l1.add(12);
        l1.add(8);
        l1.add(45);
        l1.add(59);
       //l1.add(null);
        l1.add(1);
        //l1.add(null);
        System.out.println(l1);

        //remove ---> index
        l1.remove(2);
        System.out.println(l1);

        //search --> index
        System.out.println(l1.get(2));
        System.out.println(l1.get(6));

        //size
        System.out.println(l1.size());

        //sort
        Collections.sort(l1);
        System.out.println(l1);

        //traverse
        for(Integer i:l1){
            System.out.println(i);
        }

    }
}
