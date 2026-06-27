import java.util.Random;

public class FrequencyArray {
    public static void main(String[] args) {

        Random rand = new Random();
        int N = 10;
        int K = 5;
        int[] A = new int[N];
        int[] F = new int[K + 1];

        System.out.print("Массив A: ");
        for (int i = 0; i < N; i++) {
            A[i] = rand.nextInt(K) + 1;
            System.out.print(A[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < N; i++) {
            F[A[i]]++;
        }

        System.out.println("Частота чисел:");
        for (int i = 1; i <= K; i++) {
            System.out.println("Число " + i + ": " + F[i] + " раз");
        }
    }
}