package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_5 {
    public static void  main (String[] args){

        // Kriptovalyutanın artımı - Task 5


        double ilkinQiymet = 1000;
        double qiymet = ilkinQiymet;
        int il = 0;

        while (qiymet < ilkinQiymet * 2) {
            qiymet = qiymet + qiymet * 8 / 100;

            il++;

            System.out.println("İl " + il + ": " + qiymet + " AZN");
        }

        System.out.println("Ümumi il sayı: " + il);
    }
}