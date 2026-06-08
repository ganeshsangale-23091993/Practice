package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class ArrayListHashMap {
    public static void main(String[] args) {

        ArrayList<String> maharashtra = new ArrayList<String>();
        maharashtra.add("Pune");
        maharashtra.add("Mumbai");
        maharashtra.add("Nagpur");

        ArrayList<String> karnataka = new ArrayList<String>();
        karnataka.add("Bengalore");
        karnataka.add("Mysore");

        ArrayList<String> madhyapradesh = new ArrayList<String>();
        madhyapradesh.add("Indore");
        madhyapradesh.add("Bhopal");

        HashMap<String,ArrayList<String>> hmstate = new HashMap<String,ArrayList<String>>();
        hmstate.put("MH",maharashtra);
        hmstate.put("KAR",karnataka);
        hmstate.put("MP",madhyapradesh);

        HashMap<String,HashMap<String,ArrayList<String>>> hmcountry = new HashMap<String,HashMap<String,ArrayList<String>>>();
        hmcountry.put("India",hmstate);

//        Set<String> s = hmcountry.keySet();
//
//        for (String str : s) {
//            System.out.println(str);
//            System.out.println(hmcountry.get(str));
        for (String country : hmcountry.keySet()) {
            System.out.println("Country: " + country);

            HashMap<String,ArrayList<String>> states = hmcountry.get(country);

            for (String state : states.keySet()) {
                System.out.println("State: " + state);
                System.out.println("Cities: " + states.get(state));
            }
        }
    }
}
