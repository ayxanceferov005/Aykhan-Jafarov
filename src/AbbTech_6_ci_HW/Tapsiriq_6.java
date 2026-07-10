package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_6 {
    public static void main (String[] args){

        // İstifadəçidən mobil nömrə formatında ədəd
        // (məs. kod hissəsi 050, 051, 055, 070, 077, 099-dan biri olmalıdır)
        // daxil almağı simulyasiya et: kodu daxil et, uyğun operatoru
        // (Bakcell, Azercell, Nar) çap et, uyğun deyilsə "Naməlum operator" yaz.


        Scanner sc =  new Scanner(System.in);
        System.out.println("Prefix-i daxil edin");
        String prefix = sc.next();

        switch (prefix){
            case "050":
            case "051":
            case "010":
                System.out.println("Azercell");
                break;
            case "055":
            case "099":
                System.out.println("Bakcell");
                break;
            case "070":
            case "077":
                System.out.println("Nar");
                break;
            default:
                System.out.println("Naməlum operator");
        }

    }
}
