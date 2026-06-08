package map;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo5 {
    public static void main(String[] args) {
        Map<String,String> m = new HashMap<String,String>();
        m.put("Ram","Sharma");
        m.put("Ganesh","Sangale");
        System.out.println(m);

        m.forEach((k,v) ->System.out.println("Key: " + k + " Value: " + v    ));
    }
}
