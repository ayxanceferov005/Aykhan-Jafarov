package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_6 {
    public static void  main (String[] args){

        // Sadə Kalkulyator - Task 6


        Scanner sc = new Scanner(System.in);
        System.out.println("İki ədəd daxil edin");
        double eded_1 = sc.nextDouble();
        double eded_2 = sc.nextDouble();
        System.out.println("Əməliyyat işarəsi daxil edin");
        String emeliyyatİsaresi = sc.next();


        switch (emeliyyatİsaresi) {
            case "+" :
                System.out.println("Nəticə" + (eded_1 + eded_2));
                break;
            case "-":
                System.out.println("Nəticə" + (eded_1 - eded_2));
                break;
            case "*":
                System.out.println("Nəticə" + (eded_1 * eded_2));
                break;
            case "/":
                if (eded_2 == 0) {
                    System.out.println("0-a bölmək olmaz!");
                } else {
                System.out.println("Nəticə" + (eded_1 / eded_2));}
                break;
            default:
                System.out.println("Naməlum işarə!");

        }

    }
}
