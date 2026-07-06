package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_14 {
    public static void main(String[] args){

        //Ay Nömrəsindən Rüb (Quarter) - Task 14


        Scanner sc = new Scanner(System.in);
        System.out.println("Ay nömrəsini daxil edin");
        int ayNomresi = sc.nextInt();

        switch (ayNomresi){
            case 1:
            case 2:
            case 3:
                System.out.println("I rüb");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("II rüb");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("III rüb");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("IV rüb");
                break;
            default:
                System.out.println("Yanlış ay nömrəsi");


        }


    }
}
