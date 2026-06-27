//Даны два отсортированных по возрастанию массива целых чисел A длиной N и B
//длиной M. Объедините эти массивы в один отсортированный по возрастанию массив
//C длиной N + M.


public class MassPlusMass {
        public static void main(String[] args) {

            int[] A = {1, 3, 5, 7, 9};
            int[] B = {2, 4, 6, 8, 10};

            int N = A.length;
            int M = B.length;
            int[] C = new int[N + M];

            int i = 0;
            int j = 0;
            int k = 0;

            while (i < N && j < M) {
                if (A[i] <= B[j]) {
                    C[k] = A[i];
                    i++;
                } else {
                    C[k] = B[j];
                    j++;
                }
                k++;
            }

            while (i < N) {
                C[k] = A[i];
                i++;
                k++;
            }

            while (j < M) {
                C[k] = B[j];
                j++;
                k++;
            }

            System.out.print("Объединенный массив: ");
            for (int x = 0; x < C.length; x++) {
                System.out.print(C[x] + " ");
            }

    }}