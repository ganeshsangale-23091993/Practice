package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo7 {
    public HashMap<Integer,String> Employee() {
        HashMap<Integer,String> hashMap = new HashMap<Integer,String>();
        hashMap.put(10,"Ganesh");
        hashMap.put(20,"Bajrang");
        hashMap.put(30,"Balaji");
        return hashMap;
    }

    public static void main(String[] args) {
        HashMapDemo7 hm = new HashMapDemo7();
        System.out.println("First Way = " + hm.Employee());

        HashMap<Integer,String> hashMap = hm.Employee();
        System.out.println("Second Way = " + hashMap);

        Map<Integer,String> map = hm.Employee();
        System.out.println("Third Way = " + map);
    }
}
