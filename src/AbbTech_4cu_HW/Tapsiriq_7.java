package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_7 {
    public static void main (String[] args){

         //Math.round() vs (int) - Task 7

        Scanner sc = new Scanner(System.in);
        System.out.println("Kəsr dəyər daxil edin: ");
        double eded = sc.nextDouble();

        int intEded = (int)eded;
        long yuvarlaq = Math.round(eded);

        System.out.println("Narrowing int-ə: " + intEded);
        System.out.println("Yuvarlaqlaşdırılmış: " + yuvarlaq);



    }
}
