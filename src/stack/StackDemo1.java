package stack;

import java.util.Stack;

public class StackDemo1 {
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push("G");
        s.push("A");
        s.push("N");
        s.push("E");
        s.push("S");
        s.push("H");
        System.out.println(s);
        for (Object i : s) {
            System.out.println(i);
        }
        System.out.println(s.search("X"));
    }
}
