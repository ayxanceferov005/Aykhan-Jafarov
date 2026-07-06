package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_3 {
    public static void  main (String[] args){

        // İmtahan Qiymətləndirməsi - Task 3

        Scanner sc = new Scanner(System.in);
        System.out.println("Balınızı daxil edin");
        int bal = sc.nextInt();

        if (100>=bal && bal>=90){
            System.out.println("Əla (5)");
        } else if (89>=bal && bal>=80) {
            System.out.println("Çox yaxşı (4)");
        } else if (79>=bal && bal>=70) {
            System.out.println("Yaxşı (3)");
        } else if (69>=bal && bal>=60) {
            System.out.println("Kafi (2)");
        } else if (59>=bal && bal>=0) {
            System.out.println("Qeyri-kafi (1)");
        } else {
            System.out.println("Yanlış bal!");
        }

    }
}
