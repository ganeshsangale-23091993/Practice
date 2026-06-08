package arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class ArrayListDemo10 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        for (int i = 1;i<=5;i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter 1st mobile numbers: ");
                String mobileNumber1 = sc.next();
            System.out.println("Enter 2nd mobile numbers: ");
            String mobileNumber2 = sc.next();
            System.out.println("Enter 3rd mobile numbers: ");
            String mobileNumber3 = sc.next();
            System.out.println("Enter 4th mobile numbers: ");
            String mobileNumber4 = sc.next();
            System.out.println("Enter 5th mobile numbers: ");
            String mobileNumber5 = sc.next();

                list.add(mobileNumber1);
                list.add(mobileNumber2);
                list.add(mobileNumber3);
                list.add(mobileNumber4);
                list.add(mobileNumber5);
            sc.close();
        }
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
