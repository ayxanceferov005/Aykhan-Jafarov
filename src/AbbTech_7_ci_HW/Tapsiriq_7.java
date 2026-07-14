package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_7 {
    public static void  main (String[] args){

        //Seyfin kodu - Task 7


        Scanner sc = new Scanner(System.in);

        int gizli = 275;
        int cehd = 0;

        while(true){
            System.out.print("\nƏdəd daxil edin:" );
            int eded = sc.nextInt();
            cehd++;

            if (eded==gizli){
                System.out.println("Seyf açıldı!");
                break;
            } else if (eded>gizli)
                System.out.println("Böyükdür");
            else {
                System.out.println("Kiçikdir");
            }
        }
        System.out.println("Cəhd sayı: " + cehd);
    }
}
