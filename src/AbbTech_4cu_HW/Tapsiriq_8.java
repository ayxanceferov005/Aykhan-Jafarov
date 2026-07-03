package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_8 {
    public static void main (String[] args){

        // Celsius → Fahrenheit - Task 8

        Scanner sc = new Scanner(System.in);
        System.out.println("Celsius dərəcəsini qeyd edin: ");
        int celsius = sc.nextInt();

        double fahrenheit = celsius * 9/5 + 32;
        double fahrenheitKesr = celsius * 9.0/5 + 32;

        System.out.println("Fahrenheit kəsrsiz: " + fahrenheit);
        //Hər iki dəyər İNT olduğundan cavabda kəsr hissə itir.

        System.out.println("Fahrenheit kəsrlə(düzgün): " + fahrenheitKesr);
        // 9.0/5 və ya (double)9/5 qaydası  isə, düzgün kəsr hissə ilə nəticə verir.

    }
}
