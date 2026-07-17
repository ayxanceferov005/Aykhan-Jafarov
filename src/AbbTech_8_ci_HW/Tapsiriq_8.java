package AbbTech_8_ci_HW;

public class Tapsiriq_8 {
    public static void main(String[] args) {

        // Ən böyük bal - Task 8

        int[] ballar = {67, 91, 54, 88, 73};

        int enBoyuk = ballar[0];

        for (int bal : ballar) {
            if (bal > enBoyuk) {
                enBoyuk = bal;
            } // 2-ci loopda 91 enBoyük olduqdan sonra npvbəti looplarda bütün ədədlər ondan az olur
        } // və nəticədə 91 ən boyulk eded kimi cap olunur

        System.out.println("Ən böyük bal: " + enBoyuk);
    }
}

