package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_4 {
    public static void  main (String[] args){

        // Uyğun (Keçən) İl Yoxlaması - Task 4

        //Qayda: il 4-ə bölünürsə və 100-ə bölünmürsə → uyğun ildir.
        // Amma il 400-ə bölünürsə → yenə də uyğun ildir.


        Scanner sc =  new Scanner(System.in);
        System.out.println("Ili daxil edin");
        int il = sc.nextInt();

        String netice = (il%4==0 && il%100!=0 || il%400==0) ? "Uygun il" : "Uyğun deyil";
        System.out.println(netice);
    }
}
