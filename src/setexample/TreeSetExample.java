package setexample;


import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {

        //declare
        Set<String> s1 = new TreeSet<>();

        //insert
        s1.add("apple");
        s1.add("mango");
        s1.add("guava");
        s1.add("pear");
        s1.add("grapes");
        //s1.add(null);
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
