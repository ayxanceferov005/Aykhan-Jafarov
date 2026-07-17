package AbbTech_8_ci_HW;

public class Tapsiriq_9 {
    public static void main(String[] args) {


       // Massivi doldur - Task 9

        int[] ededler = new int[8]; // nevv intle yeni massiv yaradırıq

        for (int i = 0; i < ededler.length; i++) {
            ededler[i] = (i + 1) * 10; // daha sonra şərtə uygun olaraq içini doldururuq
        }

        for (int eded : ededler) {
            System.out.print(eded + " ");
        }
    }
}
