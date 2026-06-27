import java.util.Random;

public class MassPlusK {
    public static void main(String[] args) {

        Random rand = new Random();
        int n = 5;
        int k = 2;
        int[] mas = new int[n];
        int[] result = new int[n];

        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(20);
            System.out.print(" " + mas[i]);
        }
        System.out.println();


        k = k % n;
        for (int i = 0; i < n; i++) {
            result[(i + k) % n] = mas[i];
        }


        for (int i = 0; i < result.length; i++) {
            System.out.print(" " + result[i]);
        }
    }
}