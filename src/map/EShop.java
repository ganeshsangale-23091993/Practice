package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class EShop {
    public static void main(String[] args) {
        ArrayList<String> computerAccessories = new ArrayList<String>();
        computerAccessories.add("Watch");
        computerAccessories.add("Speaker");
        computerAccessories.add("Laptop");

        ArrayList<String> electronics = new ArrayList<String>();
        electronics.add("Printer");
        electronics.add("Mouse");
        electronics.add("Keyboards");

        ArrayList<String> furniture = new ArrayList<String>();
        furniture.add("Bed");
        furniture.add("Chair");
        furniture.add("Sofa");

        HashMap<String, ArrayList<String>> categories = new HashMap<String, ArrayList<String>>();
        categories.put("Computer", computerAccessories);
        categories.put("Electronics", electronics);
        categories.put("Furniture", furniture);

        HashMap<String, HashMap<String, ArrayList<String>>> eShop = new HashMap<String, HashMap<String, ArrayList<String>>>();
        eShop.put("Mahalaxmi Store", categories);

        for (String Eshop : eShop.keySet()) {
            System.out.println("E Shop: " + Eshop);


            HashMap<String, ArrayList<String>> categoryMap = eShop.get(Eshop);
            for (String categorie : categoryMap.keySet()) {
                System.out.println("Category: " + categorie);
                ArrayList<String> products = categoryMap.get(categorie);

                for (String product : products) {
                    System.out.println("   Product : " + product);
                }
            }
        }
    }
}
