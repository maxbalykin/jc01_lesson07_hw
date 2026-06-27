import java.util.Random;

public class SecondMax {
    public static void main(String[] args) {

        Random rand = new Random();
        int N = 7;
        int[] A = new int[N];

        System.out.print("Массив: ");
        for (int i = 0; i < N; i++) {
            A[i] = rand.nextInt(20);
            System.out.print(A[i] + " ");
        }
        System.out.println();

        int max = A[0];
        int secondMax = A[0];

        for (int i = 1; i < N; i++) {
            if (A[i] > max) {
                secondMax = max;
                max = A[i];
            } else if (A[i] > secondMax && A[i] != max) {
                secondMax = A[i];
            }
        }

        System.out.println("Первый максимум: " + max);
        System.out.println("Второй максимум: " + secondMax);
    }
}