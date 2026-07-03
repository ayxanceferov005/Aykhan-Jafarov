package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_10 {
    public static void main (String[] args){

        // Tam Sistem — Sığorta Müraciəti - Task 10


        Scanner sc = new Scanner(System.in);

        System.out.println("Ad Soyadınız qeyd edin:");
        String adSoyad = sc.nextLine();

        System.out.println("Yaşınızı qeyd edin: ");
        int yas = sc.nextInt();

        System.out.println("İllik gəlirinizi qeyd edin: ");
        String illikGelir = sc.next();
        double doubleİllikGelir = Double.parseDouble(illikGelir);

        boolean adSoyadBosluqVeUzunluq = adSoyad.contains(" ") && adSoyad.length() >= 5;
        boolean yasAraligi = yas>=18 && yas<=70;
        boolean illikGelirdeyeri = doubleİllikGelir>=3000;
        boolean sonQerar = adSoyadBosluqVeUzunluq && yasAraligi && illikGelirdeyeri;


        System.out.println("\n=======================");
        System.out.printf("AD SOYAD: %s%n", adSoyad.toUpperCase());
        System.out.printf("YAŞ: %d%n", yas);
        System.out.printf("GƏLİR: %.2f AZN%n", doubleİllikGelir);

        System.out.printf("\nAd/Soyad düzgündür: %b%n", adSoyadBosluqVeUzunluq);
        System.out.printf("Yaş uyğundur: %b%n", yasAraligi);
        System.out.printf("Gəlir uyğundur: %b%n", illikGelirdeyeri);

        System.out.printf("\nÜmumi nəticə: %b%n", sonQerar);
        System.out.println("========================");











    }
}
