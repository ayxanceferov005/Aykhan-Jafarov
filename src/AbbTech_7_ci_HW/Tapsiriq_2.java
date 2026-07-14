package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_2 {
    public static void main(String[] args) {

        //Mağazanın həftəlik satışı - Task 2

        Scanner sc = new Scanner(System.in);
        System.out.println("Satış məbləğini daxil edin: ");
        double cem = 0;


        for (int i = 1; i <= 3; i++) {  // 3 günün satış məbləğini alırıq
            System.out.print(i + "-ci günün satışı: ");
            cem = cem + sc.nextDouble();
        }
        System.out.println("Ümumi məbləğ: " + cem);
                                          // Ümumi məbləği və orta günlük satışı
        //                                // (double) hesabla və çap edirik.
        double orta = (double) cem / 3;
        System.out.println("Orta günlük satış: " + orta);

        if (orta > 500){
            System.out.println("Həftə uğurludur");
        }else{                      // Həftənin uğurlu olub-olmaması şərtini yoxlayırıq
            System.out.println("Satışı artırmaq lazımdır");
        }

    }
}