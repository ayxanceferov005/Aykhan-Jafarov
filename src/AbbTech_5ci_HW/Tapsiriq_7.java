package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_7 {
    public static void  main (String[] args){

        // Kredit Qərarı -  Task 7


        Scanner sc = new Scanner(System.in);
        System.out.println("Yaşınızı qeyd edin: ");
        int yas = sc.nextInt();
        System.out.println("Aylıq gəliriniz: ");
        double ayliqGelir = sc.nextDouble();
        System.out.println("Kredit məbləğini daxil edin: ");
        double kreditMeblegi = sc.nextDouble();

        if ( yas < 21 || yas >65){
            System.out.println("Rədd edildi: yaş uyğun deyil");
        } else if (ayliqGelir<=800) {
            System.out.println("Rədd edildi: Gəlir uyğun deyil");
        }else if (kreditMeblegi < 300 || kreditMeblegi > 50000){
            System.out.println("Rədd edildi: Məbləğ uyğun deyil");
        } else {
            System.out.println("TƏSDİQ EDİLDİ!");
        }


        }
    }


