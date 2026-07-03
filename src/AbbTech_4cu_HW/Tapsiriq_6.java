package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_6 {
    public static void main (String[] args){

        // String ↔ Rəqəm Çevrilməsi - Task 6


        Scanner sc = new Scanner(System.in);
        System.out.println("Ədəd daxil edin: ");
        String stringEded = sc.next();

        int eded = Integer.parseInt(stringEded);
        int cemNetice = eded + 100;

        String stringCemNetice = String.valueOf(cemNetice);
        int uzunluq = stringCemNetice.length();

        System.out.println("Daxil edilmiş ədəd + 100 = " + cemNetice);
        System.out.println("Uzunluq: " + uzunluq);






    }
}
