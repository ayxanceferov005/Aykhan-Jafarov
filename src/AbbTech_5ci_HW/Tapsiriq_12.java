package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_12 {
    public static void main(String[] args){

        // Bilet Qiyməti - Task 12


        Scanner sc =  new Scanner(System.in);
        System.out.println("Yaşınızı qeyd edin");
        int yas = sc.nextInt();

        if (yas>=0 && yas <=5){
            System.out.println("Pulsuz");
        } else if (yas>=6 && yas <=17){
            System.out.println("5 AZN");
        } else if (yas>=18 && yas <=64) {
            System.out.println("10 AZN");
        } else if (yas>=65) {
            System.out.println("3 AZN");
        } else {
            System.out.println("Yanlış yaş");
        }

    }
}
