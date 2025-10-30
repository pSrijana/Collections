package mapexample;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {

        //declare
        Map<Integer,String> m1 = new TreeMap<>();

        //insert
        m1.put(89,"apple");
        m1.put(20,"orange");
        m1.put(67,"banana");
        m1.put(43,"grape");
        //m1.put(null,"orange");
        m1.put(5,"kiwi");
        m1.put(5,"kiwis"); //old values gets removed new value gets added
        m1.put(99,"lemon");
        m1.put(23,"banana");

        System.out.println(m1);


        //remove --> key
        m1.remove(89);
        System.out.println(m1);

        //traversing
        for(Map.Entry i : m1.entrySet()){
            System.out.println(i.getKey()+"---"+i.getValue());
        }

    }
}
