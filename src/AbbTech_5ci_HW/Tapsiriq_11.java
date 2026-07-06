package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_11 {
    public static void main(String[] args){

        // Sait yoxsa Samit - Task 11


        Scanner sc =  new Scanner(System.in);
        System.out.println("Hərf qeyd edin");
        char herf = sc.next().charAt(0);

        switch (Character.toUpperCase(herf)){
            case 'A' :
            case 'E' :
            case 'I' :
            case 'O' :
            case 'U' :
                System.out.println("Sait");
                break;
            default:
                System.out.println("Samit");

        }
    }
}
