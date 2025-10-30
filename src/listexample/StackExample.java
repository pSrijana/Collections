package listexample;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {

        //declare
        Stack<Integer> s1 = new Stack<>();

        //insert
        s1.push(1);
        s1.push(25);
        s1.push(30);
        s1.push(42);
        s1.push(56);
        s1.push(69);
        s1.push(71);
        s1.push(85);
        s1.push(90);
        s1.push(1);
        s1.push(46);
        System.out.println(s1);

        //remove
        s1.pop();
        s1.pop();
        System.out.println(s1);

        //traverse
        for(Integer i:s1) {
            System.out.println(i);
        }

    }
}
