package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_1 {
    public static void main (String[] args){

        // Hava statusu - Task 1

        Scanner sc = new Scanner(System.in);
        System.out.println("Havanın temperaturunu (°C, tam ədəd) daxil edin: ");
        int temp = sc.nextInt();

        System.out.print("Temperatur: " + temp + "°C → Status: ");

        if (temp > 25 ){
            System.out.println("Isti");
        } else if (temp>=15) {
            System.out.println("Mülayim");
        } else if ( temp > 0){
            System.out.println("Soyuq");
        } else {
            System.out.println("Şaxta");
        }
    }
}
