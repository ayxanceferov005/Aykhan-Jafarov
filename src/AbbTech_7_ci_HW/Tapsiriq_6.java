package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_6 {
    public static void  main (String[] args){

        // Aviaşirkət kodu - Task 6


        Scanner sc = new Scanner(System.in);
        System.out.print("Uçuş kodunun ilk 2 hərfini daxil edin: ");
        String kod = sc.next();

        switch (kod.toUpperCase()){
            case "AZ":
                System.out.println("Azerbaijan Airlines");
                break;
            case "TK":
                System.out.println("Turkish Airlines");
                break;
            case "QR":
                System.out.println("Qatar Airways");
                break;
            default:
                System.out.println("Naməlum aviaşirkət");
        }

    }
}
