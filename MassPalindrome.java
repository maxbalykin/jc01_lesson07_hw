import java.util.Random;

public class MassPalindrome {
    public static void main(String[] args) {

        Random rand = new Random();
        int n = 6;
        int[] mas = new int[n];


        for (int i = 0; i < mas.length; i++) {
            mas[i] = rand.nextInt(2);
            System.out.print(" " + mas[i]);
        }
        System.out.println();


        for (int i = 0; i < mas.length/2; i++) {

            if(mas[i] != mas[mas.length - 1 - i]){
                System.out.println("Массив не палиндром");
                return;
            }

        }
        System.out.println("Массив палиндром");
    }}