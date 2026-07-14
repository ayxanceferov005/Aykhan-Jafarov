package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_3 {
    public static void main (String[] args){

        // Anbar stoku - Task 3

        Scanner sc = new Scanner(System.in);
        System.out.println("İlkin stok 200 ədəddir");  // İlkin stok ədəd məlumdur
        int ilkinStok = 200;

        while (true){
            System.out.println("Əməliyyat saylarını daxil et: ");
            int emeliyyat = sc.nextInt();  // Əməliyyat saylarını alırıq

            if (emeliyyat==0){
                System.out.println("Dayandırıldı"); // 0 yazılarsa dayanması şərti veririk
                break;
            }
            ilkinStok = ilkinStok + emeliyyat; // Hesablamanı bu qaydada edirik
            System.out.println("Yeni stok: " + ilkinStok);

        }

    }
}
