package AbbTech_6_ci_HW;

import java.util.Scanner;

public class Tapsiriq_4 {
    public static void main (String[] args){

        // Ən yaxşı nəticə - Task 4

        Scanner sc = new Scanner(System.in);

        int maxQol = -1;
        int oyuncuNo = 0;


        for (int i=1 ; i<=5 ; i++){  // ardıcıl məlumatları almaq üçün və bəlli olduğundan for işlədirik.
            System.out.println(i+"-ci oyunçunun qol sayını daxil et: ");
            int qol = sc.nextInt();

            if (qol > maxQol) {
                maxQol = qol;
                oyuncuNo = i;
            }
        }

        System.out.println("Ən çox qol vuran oyunçu: " + oyuncuNo);
        System.out.println("Qol sayı: " + maxQol);

        }





    }

