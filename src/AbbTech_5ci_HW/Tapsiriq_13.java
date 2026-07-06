package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_13 {
    public static void main(String[] args){

        // BMI Kateqoriyası - Task 13


        Scanner sc = new Scanner(System.in);
        System.out.println("Çəkinizi qeyd edin (kg)");
        double ceki = sc.nextDouble();
        System.out.println("Boyunuzu qeyd edin (metr)");
        double boy = sc.nextDouble();

        double netice = ceki/(boy*boy);

        if (netice<18.5){
            System.out.println("Arıq");
        } else if (netice>=18.5 && netice<=24.90){
            System.out.println("Normal");
        } else if (netice>=25 && netice<=29.9){
            System.out.println("Artıq çəkili");
        } else {
            System.out.println("Piylənmə");
        }

    }
}
