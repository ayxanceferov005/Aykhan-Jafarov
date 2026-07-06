package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_2 {
    public static void  main (String[] args){

        // Üç Ədəddən Ən Böyüyü - Task 2


        Scanner sc  =  new Scanner(System.in);
        System.out.println("3 tam ədəd qeyd edin: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a>=b && a>=c) {
            System.out.println("Ən böyük: " + a);
        } else if (b>=c && b>=a) {
            System.out.println("Ən böyük: " + b);
        } else {
            System.out.println("Ən böyük: " + c);
        }

        if (a<=b && a<=c) {
            System.out.println("Ən kiçik: " + a);
        } else if (b<=c && b<=a) {
            System.out.println("Ən kiçik: " + b);
        } else {
            System.out.println("Ən kiçik: " + c);
        }



    }
}
