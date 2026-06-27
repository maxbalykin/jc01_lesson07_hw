import java.util.Random;

public class ReverseRange {
    public static void main(String[] args) {

        Random rand = new Random();
        int N = 10;
        int L = 2;
        int R = 6;
        int[] A = new int[N];

        System.out.print("Исходный массив: ");
        for (int i = 0; i < N; i++) {
            A[i] = rand.nextInt(20);
            System.out.print(A[i] + " ");
        }
        System.out.println();

        System.out.println("L = " + L + ", R = " + R);

        while (L < R) {
            int temp = A[L];
            A[L] = A[R];
            A[R] = temp;
            L++;
            R--;
        }

        System.out.print("Результат: ");
        for (int i = 0; i < N; i++) {
            System.out.print(A[i] + " ");
        }
    }
}