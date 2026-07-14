package AbbTech_7_ci_HW;

import java.util.Scanner;

public class Tapsiriq_4 {
    public static void  main (String[] args){

        // Ən sürətli qaçışçı - Task 4

        Scanner sc =  new Scanner(System.in);

        int minTime=-1;
        int playerNo=0;

        for (int i = 1; i <= 3 ; i++){
            System.out.print(i+"-ci qaçışçının vaxtı: ");
            int time = sc.nextInt();


        if ( i == 1 || time < minTime){
            minTime=time;
            playerNo=i;
        }
        }

        System.out.println("Ən sürətli qaçışçı: " + playerNo);
        System.out.println("Vaxtı: " + minTime + " saniyə");
}
    }