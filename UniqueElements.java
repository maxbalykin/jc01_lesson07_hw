import java.util.Random;

public class UniqueElements {
    public static void main(String[] args) {

        Random rand = new Random();
        int N = 10;
        int[] mass = new int[N];

        System.out.print("Массив A: ");
        for (int i = 0; i < N; i++) {
            mass[i] = rand.nextInt(8);
            System.out.print(mass[i] + " ");
        }
        System.out.println();

        int[] B = new int[N];
        int count = 0;

        for (int i = 0; i < N; i++) {
            boolean isUnique = true;

            // Проверяем, есть ли такой элемент в массиве еще раз
            for (int j = 0; j < N; j++) {
                if (i != j && mass[i] == mass[j]) {
                    isUnique = false;
                    break;
                }
            }

            // Проверяем, не добавили ли мы уже этот элемент
            if (isUnique) {
                boolean alreadyAdded = false;
                for (int j = 0; j < count; j++) {
                    if (mass[i] == B[j]) {
                        alreadyAdded = true;
                        break;
                    }
                }

                if (!alreadyAdded) {
                    B[count] = mass[i];
                    count++;
                }
            }
        }

        System.out.print("Уникальные элементы: ");
        for (int i = 0; i < count; i++) {
            System.out.print(B[i] + " ");
        }
    }
}