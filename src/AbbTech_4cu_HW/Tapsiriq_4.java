package AbbTech_4cu_HW;

import java.util.Scanner;
import java.util.SortedMap;

public class Tapsiriq_4 {

    public static void main (String[] args){

        // Dəyişənlərin Yerini Dəyişin (Swap) - Task 4

        Scanner sc = new Scanner(System.in);
        System.out.println("a dəyərini daxil edin: ");

        int a = sc.nextInt();

        System.out.println("b dəyərini daxil edin: ");
        int b = sc.nextInt();


        System.out.println("Dəyişiklikdən əvvəl: ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("Dəyişiklikdən sonra: ");
        System.out.println("a = " + a);
        System.out.println("b = " + b);





    }
}
