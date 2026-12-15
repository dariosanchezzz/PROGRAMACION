import java.util.Scanner;

public class ArrayDoble {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];
        int[] b = new int[5];

        for (int i = 0; i < a.length; i++) {
            System.out.print("Introduce un número: ");
            a[i] = sc.nextInt();
        }

        for (int i = 0; i < a.length; i++) {
            b[i] = a[i] * 2;
        }

        System.out.println("Los números multiplicados por 2 son:");

        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}