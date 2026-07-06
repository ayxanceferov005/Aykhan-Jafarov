package AbbTech_5ci_HW;

import java.util.Scanner;

public class Tapsiriq_1 {
    public static void  main (String[] args){

        // Cüt/Tək və İşarə - Task 1

        Scanner sc = new Scanner(System.in);
        System.out.println("Tam ədəd daxil edin: ");
        int tamEded = sc.nextInt();

        if (tamEded%2==0) {
            System.out.println("Ədəd cütdür");
        } else {
                System.out.println("Ədəd təkdir");
            }

        if (tamEded>0){
            System.out.println("Ədəd müsbətdir");
        } else if (tamEded<0){
            System.out.println("Ədəd mənfidir");
        }else {
            System.out.println("Ədəd 0-a bərabərdir");
        }


        }

    }

