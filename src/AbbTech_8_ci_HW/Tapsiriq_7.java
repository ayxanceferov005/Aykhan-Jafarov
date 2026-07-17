package AbbTech_8_ci_HW;

public class Tapsiriq_7 {
    public static void main(String[] args) {

        //  Cüt ədədləri say - Task 7

        int[] ededler = {7, 12, 5, 20, 33, 46, 9};
        int cutSayi = 0;
        for (int eded : ededler){

            if (eded%2==0){ // növbəti if-lə sadəcə 2-ə modulusla qalıqsız bölünəni tapırıq
                cutSayi++;
            }
        }

        System.out.println("Cüt ədədlərin sayı: " + cutSayi);
    }
}
