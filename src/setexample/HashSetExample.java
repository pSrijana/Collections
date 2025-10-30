package setexample;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {

        //for multiple data types
        Set<Object> set = new HashSet<>();
        set.add(1);
        set.add('a');
        set.add(12.45);
        set.add("hi");


        //declare
        Set<String> s1 = new HashSet<>();

        //insert
        s1.add("apple");
        s1.add("mango");
        s1.add("guava");
        s1.add("pear");
        s1.add("grapes");
        s1.add(null);
        s1.add("apple");
        s1.add("banana");
        System.out.println(s1);

        //remove --->element
        s1.remove("apple");
        System.out.println(s1);

        //traversing
        for(String i:s1){
            System.out.println(i);
        }

    }

}
