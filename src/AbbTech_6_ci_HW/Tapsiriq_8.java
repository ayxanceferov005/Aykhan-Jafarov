package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_8 {
    public static void main(String[] args) {

        // Bilet qiyməti -  Task 8

        Scanner sc = new Scanner(System.in);

        System.out.print("Yaşı daxil edin: ");
        int yas = sc.nextInt();

        double qiymet;

        if (yas <= 7) {
            qiymet = 0;
        } else if (yas <= 17) {
            qiymet = 3;
        } else if (yas <= 64) {
            qiymet = 7;
        } else {
            qiymet = 4;
        }

        System.out.println("Bilet qiyməti: " + qiymet + " AZN");

        System.out.print("Neçə bilet alacaqsınız? ");
        int biletSayi = sc.nextInt();

        double umumiMebleg = qiymet * biletSayi;

        System.out.println("Ümumi məbləğ: " + umumiMebleg + " AZN");



    }
}
