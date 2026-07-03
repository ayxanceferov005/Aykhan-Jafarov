package AbbTech_4cu_HW;

import java.util.Scanner;

public class Tapsiriq_9 {
    public static void main (String[] args){

        // Email Yoxlanışı - Task 9


        Scanner sc = new Scanner(System.in);
        System.out.println("Email ünvanı daxil edin: ");
        String email = sc.next();

        boolean simvolVarMi = email.contains("@");
        boolean noqteVarmi = email.contains(".");
        boolean simvoldanEvvel2 = email.indexOf("@") >= 2;

        System.out.println("\"@\" varmı: " + simvolVarMi);
        System.out.println("\".\" varmı: " + noqteVarmi);
        System.out.println("\"@\"-dən əvvəl ən azı 2 simvol varmı: " + simvoldanEvvel2);

    }

}
