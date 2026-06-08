package set;

import java.util.HashSet;

public class HashSetDemo6 {
    public static void main(String[] args) {
        HashSet hs = new HashSet();
        hs.add(10);
        hs.add(20);
        hs.add(30);
        hs.add("Ganesh");
        hs.add("Pune");
        System.out.println(hs);
        System.out.println(hs.size());
        System.out.println(hs.remove("Pune"));
        System.out.println(hs.size());
        System.out.println(hs.contains("Pune"));
        System.out.println(hs.contains("Ganesh"));

        HashSet hs1 = new HashSet();
        hs1.add(40);
        hs1.add(50);
        hs1.add(60);
        hs.addAll(hs1);
        System.out.println(hs);
    }
}
